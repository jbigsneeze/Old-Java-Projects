package mandelbrot;

import java.awt.geom.Point2D;

public class Mandelbrot
{
	private int beta = 500;
	private volatile boolean abort = false;
	private volatile boolean generating = false;
	private volatile int genCount = 0;
	private final int numCellsSqrt = 2; // 4x4 = 16
	
	private Mandelbrot()
	{
		new GUI(this);
	}

 	/**
 	 * @return Where the given complex number diverges from the origin-centered
 	 * circle of radius 2 after {@code beta} number of tries.
 	 */
	private int divergesAt(double real, double complex)
	{
		ComplexNumber z = new ComplexNumber(0, 0);
		
		for(int i = 0; i < beta; i++)
		{
			z.add(z.square(), new ComplexNumber(real, complex));
			if(z.real*z.real + z.complex*z.complex > 4)
			{
				return i;
			}
		}
		
		// The given ComplexNumber did not diverge, so treat it as part of the fractal
		// and color it black.
		return 0;
	}
	
	/*
	private Color computeColor(int iterations)
	{
        // To obtain a smooth transition from one color to another, we need to use
        // three smooth, continuous functions that will map every number t.
        // A slightly modified version of the Bernstein polynomials will do, as they are
        // continuous, smooth and have values in the [0, 1) interval.
        // Therefore, mapping the results to the range for r, g, b is as easy as multiplying
        // each value by 255.
        double t = (double)iterations / (double)MAX_ITERATIONS;
        int r = (int)(9 * (1 - t)*t*t*t * 255);
        int g = (int)(15 * (1 - t)*(1 - t)*t*t * 255);
        int b = (int)(8.5*(1 - t)*(1 - t)*(1 - t)*t * 255);
        return new Color(r, g, b);
    }*/
	
	/**
	 * Generates a value for every pixel in the region bounded by {@code (tl, br)}.
	 * 
	 * @param tl - The top-left point of the region to generate, in window coordinates
	 * @param br - The bottom-right point of the region to generate, in window coordinates
	 * @param width - The width of the region to generate, in pixels
	 * @param px - The array of pixels to fill
	 * @param id - A unique number to identify the Thread executing this method
	 */
	private void generatePixels(Point2D.Double tl, Point2D.Double br, int width, int[] px, int id)
	{
//		final long startTime = System.nanoTime();
		System.out.printf("Thread %d: from %s to %s\n", id, tl, br);
		
		// Stuff in Cartesian coordinates
		Point2D.Double start = GUI.wtc(tl);
		Point2D.Double end = GUI.wtc(br);
		double increment = (end.x - start.x)/(double)(width - 1);

		for(double y = start.y, y2 = y*y, cy = 0; cy < width; y += increment, y2 = y*y, cy++)
		{
			// Stop computing if a new zoom/pan is commanded
			if(abort)
			{
				abort = false;
				System.out.printf("(%d) Aborting thread %d at cy %d\n", genCount, id, (int)cy);
				break;
			}
			for(double cx = 0, x = start.x; cx < width; x += increment, cx++)
			{
				if(x*x + y2 > 4)
				{
					continue;
				}
				// Get the beta value where the ComplexNumber diverges
				int n = divergesAt(x, y);
				int color = 0xFF000000;
				
				double t = n / 255.0;
				color |= (int)(9*(1 - t)*t*t*t * 255);
				color |= (int)(15*(1 - t)*(1 - t)*t*t * 255);
				color |= (int)(8.5*(1 - t)*(1 - t)*(1 - t)*t * 255);
				
				int xPixel = (int)(tl.x + cx);
				int yPixel = (int)(tl.y + cy);
				
				// TODO weird bugfix - need to *numCellsSqrt
				px[yPixel*width*numCellsSqrt + xPixel] = color;
			}
		}

//		long elapsedTime = System.nanoTime() - startTime;
//		System.out.printf("thread %d time: %.3fs\n", threadID, elapsedTime / 1000000000.0);
	}
	
	/**
	 * Clamps a {@code Color} coordinate to stay inside [0, 255]
	 */
	private int clamp(double color)
	{
		if(color < 0)
		{
			return 0;
		}
		if(color > 255)
		{
			return 255;
		}
		return (int)color;
	}
	
	/**
	 * Clamps a {@code Color} coordinate to stay inside [0, 255]
	 */
	private int wrap(double color)
	{
		return (int)(color % 255);
	}

	int[] generatePixels(Point2D.Double tl, Point2D.Double br)
	{
		System.out.printf("(%d) Generating on thread: %s\n",
				genCount, Thread.currentThread().getName());
		long startTime = System.nanoTime();
		////////////////////////////////////////////////////////////////
		
		int[] pixels = new int[GUI.SIZE*GUI.SIZE];
		Thread[][] genThreads = new Thread[numCellsSqrt][numCellsSqrt];
		int cellWidth = (int)(br.x - tl.x)/numCellsSqrt; // How many pixels wide each cell is

		generating = true;
		for(Int y = new Int(0); y.val < numCellsSqrt; y.val++)
		{
			for(Int x = new Int(0); x.val < numCellsSqrt; x.val++)
			{
				genThreads[x.val][y.val] = new Thread(new Runnable()
				{
					int xi = x.val, yi = y.val;
					
					@Override
					public void run()
					{
						// top-left and bottom-right points in window coordinates (not Cartesian)
						Point2D.Double tlLocal = new Point2D.Double(xi*cellWidth, yi*cellWidth);
						Point2D.Double brLocal = new Point2D.Double(tlLocal.x + cellWidth,
																	tlLocal.y + cellWidth);

						generatePixels(tlLocal, brLocal, cellWidth, pixels, yi*numCellsSqrt + xi);
					}
				});
//				genThreads[x.val][y.val].start();
			}
		}
		genThreads[numCellsSqrt - 1][numCellsSqrt - 1].start(); // debugging
		
		for(int i = 0; i < numCellsSqrt*numCellsSqrt; i++)
		{
			try
			{
				genThreads[i/numCellsSqrt][i%numCellsSqrt].join();
			}
			catch(InterruptedException e)
			{
				e.printStackTrace();
			}
		}
		generating = false;

		////////////////////////////////////////////////////////////////
		long elapsedTime = System.nanoTime() - startTime;
		System.out.printf("(" + genCount++ + ") Done. Took %.3fs\n\n", elapsedTime / 1000000000.0);
		
		return pixels;
	}

	void abortProcessing()
	{
		if(generating)
		{
			abort = true;
		}
	}
	
	void setBeta(int beta)
	{
		this.beta = beta;
	}

	int getBeta()
	{
		return beta;
	}

	public static void main(String[] args)
	{
		new Mandelbrot();
		
//		ComplexNumber cn = new ComplexNumber(-0.5, 1);
//		
//		System.out.println(cn.real*cn.real + cn.complex*cn.complex);
//		System.out.println(cn.square());
//		System.out.println();
//
//		System.out.println(cn.real*cn.real + cn.complex*cn.complex);
//		System.out.println(cn.square());
//		System.out.println();
//
//		System.out.println(cn.real*cn.real + cn.complex*cn.complex);
//		System.out.println(cn.square());
//		System.out.println();
//
//		System.out.println(cn.real*cn.real + cn.complex*cn.complex);
//		System.out.println(cn.square());
//		System.out.println();
	}
}


/*

- write pixels to 2D array, then paint BufferedImage once per frame
- use getRBGArray, not getRGB for individual pixels
- when panning, only recalculate new areas that were previously offscreen
- creation & disposal of ComplexNumber objects on-the-fly is expensive. Use literals, or pre-create objects in a large array
- as soon as pan/zoom request is made, abort current processing and start on the new frame
- use quadtree rendering to subdivide areas and then decide which ones to recalculate
- reduce as much calculation inside the loop as possible--pre-compute everything that can be (dynamic lookup table)
- use the GPU
- SIMD: http://www.cs.uu.nl/docs/vakken/magr/2017-2018/files/SIMD%20Tutorial.pdf
- use a Thread pool rather than dynamically creating Threads for each calculation
- don't calculate the square of a CN twice (once in out-of-bounds test, once in the algorithm)
- since this fractal is symmetrical about the x-axis, only compute one half



*/
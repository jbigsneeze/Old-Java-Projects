package mandelbrot;

import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class Mandelbrot
{
	private int beta = 14;
	private int resolution = 248;
	private GUI gui;
	private volatile int ready = 0;
	
 	public Mandelbrot()
	{
		gui = new GUI(this);
	}

	public boolean diverges(double real, double complex)
	{
		ComplexNumber cn = new ComplexNumber(real, complex);
		ComplexNumber z = new ComplexNumber(0);
		for(int i = 0; i < beta; i++)
		{
			z.add(z.square(), cn);
			if(z.real*z.real + z.complex*z.complex > 4)
				return true;
		}
		return false;
	}

	private List<Line2D.Double> generatePoints(final double startX, final double startY,
		final double endX, final double endY, int threadID)
	{
		final long startTime = System.nanoTime();
		
		List<Line2D.Double> lines = new ArrayList<>(10000000);
		double epsilon = 0.01;
		double benchmark = -2;
		for(double y = startY; y < endY; y += 1.0/resolution)
		{
			if(Math.abs(y - benchmark) < epsilon)
			{
				if(ready >= 2 && threadID == 1)
					gui.updateProgress(String.format("%.0f%%\n", (benchmark + 2)*50));
				benchmark += 0.1;
			}
			for(double x = startX; x <= endX; x += 1.0/resolution)
			{
				if(x*x + y*y > 4)
					continue;
				if(!diverges(x, y))
				{
					double lx = GUI.PANEL_SIZE / 2 + x * (GUI.PANEL_SIZE / 4);
					double ly = GUI.PANEL_SIZE / 2 + y * (GUI.PANEL_SIZE / 4);
					lines.add(new Line2D.Double(lx, ly, lx, ly));
				}
			}
		}
		ready++;

		long elapsedTime = System.nanoTime() - startTime;
		System.out.printf("thread %d time: %.2fs\n", threadID, elapsedTime / 1000000000.0);
		return lines;
	}

	public List<Line2D.Double> generatePoints(final Point2D.Double tl, final Point2D.Double br)
	{
		System.out.println("generating... ");
		long startTime = System.nanoTime();
		final AtomicBoolean done1 = new AtomicBoolean(false);
		final AtomicBoolean done2 = new AtomicBoolean(false);
		final List<Line2D.Double> lines1 = new ArrayList<>();
		final List<Line2D.Double> lines2 = new ArrayList<>();
		
		new Thread(new Runnable() {
			@Override
			public void run() {
				lines1.addAll(
					generatePoints(convert(tl.x), convert(tl.y), convert(br.x), convert(br.y), 1));
				done1.set(true);
			}
		}).start();
		
//		new Thread(new Runnable() {
//			@Override
//			public void run() {
//				lines2.addAll(
//					generatePoints(convert(tl.x), convert(tl.y)+2, convert(br.x), convert(br.y), 2));
				done2.set(true);
//			}
//		}).start();

		while(!done1.get() || !done2.get())
		{
			try {
				Thread.sleep(1);
			} catch (InterruptedException e) {}
		}
		List<Line2D.Double> lines = new ArrayList<>(lines1);
		lines.addAll(lines2);

		long elapsedTime = System.nanoTime() - startTime;
		System.out.printf("generating time: %.2fs\n", elapsedTime / 1000000000.0);
		return lines;
	}
	
	private double convert(double d)
	{
		return (d * 4.0 / GUI.PANEL_SIZE) - 2;
	}

	void setBeta(int beta)
	{
		this.beta = beta;
	}

	void setResolution(int resolution)
	{
		this.resolution = resolution;
	}

	int getBeta()
	{
		return beta;
	}

	int getResolution()
	{
		return resolution;
	}

	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		new Mandelbrot();
	}
}
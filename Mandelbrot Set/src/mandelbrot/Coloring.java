package mandelbrot;

public class Coloring
{
	// Lava
//	color |= clamp(0.5*n*n*n) << 16;
//	color |= clamp(0.5*n*n) << 8;
//	color |= clamp(0.5*n);
	
	// Exp
//	color |= wrap(4*x*n) << 16;
//	color |= wrap(2*y*n) << 8;
//	color |= wrap(2*n);
//	
	// Exp2
//	color |= wrap(2*n) << 16;
//	color |= wrap(2*x*n) << 8;
//	color |= wrap(4*y*n);
	
	// Dull
//	color |= clamp(6*x*n) << 16;
//	color |= clamp(3*y*n) << 8;
//	color |= clamp(0.01*n*n);
	
	// Tentacles
//	color |= clamp(2*x*y*n) << 16;
//	color |= wrap(0.5*n*n) << 8;
//	color |= wrap(100*n);
	
	// Edited tentacles
//	color |= clamp(2*x*y*n) << 16;
//	color |= wrap(0.5*n*n) << 8;
//	color |= wrap(0.00008*n*n);
	
	// Crazy
//	color |= wrap(5*x*n) << 16;
//	color |= wrap(3*y*n) << 8;
//	color |= wrap(x*y*n*n);
	
	// Super crazy
//	color |= wrap(2*x*5*x*n) << 16;
//	color |= wrap(2*y*3*y*n) << 8;
//	color |= wrap(2*n*x*y*n*n);
	
	// Quad
//	color |= wrap(x*y) << 16;
//	color |= wrap(x*n) << 8;
//	color |= wrap(y*n);

	

//	private double[][] factors =
//	{
//	//     c  x  y  n
//		{  2, 1, 1, 1},
//		{0.5, 0, 0, 2},
//		{100, 0, 0, 1}
//	};

//	factors = new double[][]
//	{
//		{rc, rx, ry, rn},
//		{gc, gx, gy, gn},
//		{bc, bx, by, bn}
//	};
	
	
	
	//     Coefficient  Power of x  Power of y  Power of n
	double          rc,         rx,         ry,         rn; // Red
	double          gc,         gx,         gy,         gn; // Blue
	double          bc,         bx,         by,         bn; // Green
	
	
	private int color = 0xFF000000;

	Coloring(double rc, int rx, int ry, int rn,
			 double gc, int gx, int gy, int gn,
			 double bc, int bx, int by, int bn)
	{

		// Initializing to the "tentacles" coloring
		rc =   2; rx = 1; ry = 1; rn = 1;
		gc = 0.5; gx = 0; gy = 0; gn = 2;
		bc = 100; bx = 0; by = 0; bn = 1;
		
	}
	
	int getColorInt(int x, int y, int n)
	{

		color |= wrap(rc*) << 16;
		color |= wrap(gc*) << 8;
		color |= wrap(bc*);
		
		return color;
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
}

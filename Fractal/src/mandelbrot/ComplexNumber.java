package mandelbrot;

public class ComplexNumber
{
	public double real, complex; //TODO final

	public ComplexNumber(double real, double complex)
	{
		this.real = real;
		this.complex = complex;
	}

	public ComplexNumber(double real)
	{
		this.real = real;
		complex = 0;
	}
	
	public ComplexNumber(ComplexNumber cn)
	{
		this.real = cn.real;
		this.complex = cn.complex;
	}
	
	public void add(ComplexNumber cn1, ComplexNumber cn2)
	{
		real = cn1.real + cn2.real;
		complex = cn1.complex + cn2.complex;
	}

	public ComplexNumber square()
	{
//		double f = real * real;
//		double o = real * complex;
//		double i = real * complex;
//		double l = -(complex * complex);
		double realTemp = real;
		real = real * real - complex * complex;
		complex = realTemp * complex * 2;
		return this;
	}
	
	@Override
 	public String toString()
	{
		return real + " + " + complex + "i";
	}
}
package edu.iastate.cs228.hw3;

/**
 * @author Joshua Bicknese
 */
public class PrimeFactor 
{
	public int prime; 		 // prime factor
	public int multiplicity; // number of times the prime factor appears in a factorization

	/**
	 * Precondition: p is a prime number.  
	 * 
	 * @param p	 prime
	 * @param m  multiplicity
	 * @throws IllegalArgumentException if m < 1 
	 */
	public PrimeFactor(int p, int m) throws IllegalArgumentException
	{
		if(m < 1)
			throw new IllegalArgumentException("m must be >= 1");
		prime = p;
		multiplicity = m;
	}

	@Override
	public PrimeFactor clone() 
	{
		return new PrimeFactor(prime, multiplicity);
	}

	/**
	 * Prints out, for instance "2^3" if prime == 2 and multiplicity == 3, or "5" if 
	 * prime == 5 and multiplicity == 1.
	 */
	@Override
	public String toString() 
	{
		if(multiplicity == 1)
			return Integer.toString(prime);
		
		return prime + "^" + multiplicity;
	}
	
	@Override
	public boolean equals(Object o)
	{
		if(o == null || o.getClass() != this.getClass())
			return false;
		PrimeFactor other = (PrimeFactor) o;
		
		return prime == other.prime && multiplicity == other.multiplicity;
	}

	@Override
	public int hashCode()
	{
		return super.hashCode();
	}
}
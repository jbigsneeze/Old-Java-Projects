package edu.iastate.cs228.hw3;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/**
 * @author Joshua Bicknese
 */
public class PrimeFactorization implements Iterable<PrimeFactor>
{
	private static final long OVERFLOW = -1;
	private long value = 1; 	// the factored integer 
	// it is set to OVERFLOW when the number is greater than 2^63-1, 
	// the largest number representable by the type long. 

	/**
	 * Reference to dummy node at the head.
	 */
	private Node head;

	/**
	 * Reference to dummy node at the tail.
	 */
	private Node tail;

	private int size; // number of distinct prime factors
	
	/**
	 * Default constructor constructs an empty list to represent the number 1.
	 * Combined with the add() method, it can be used to create a prime factorization. 
	 */
	public PrimeFactorization() 
	{	 
		this(1);
	}

	/** 
	 * Obtains the prime factorization of n and creates a doubly linked list to store the result.
	 * Follows the algorithm in Section 1.2 of the project description. 
	 * 
	 * @param n
	 * @throws IllegalArgumentException if n < 1
	 */
	public PrimeFactorization(long n) throws IllegalArgumentException
	{
		if(n < 1)
			throw new IllegalArgumentException();
		head = new Node();
		tail = new Node();
		head.next = tail;
		tail.previous = head;
		for(int d = 2; d*d <= n; d++)
		{
			if(n % d == 0)
			{
				int mult = 0;
				while(n % d == 0)
				{
					n = n / d;
					mult++;
				}
				add(d, mult);
			}
		}
		if(isPrime(n))
			add((int) n, 1);		
		updateValue();
	}

	/**
	 * Copy constructor. It is unnecessary to verify the primality of the numbers in the list.
	 * 
	 * @param pf
	 */
	public PrimeFactorization(PrimeFactorization pf)
	{
		this(pf.toArray());
	}

	/**
	 * Constructs a factorization from an array of prime factors. Useful when the number is 
	 * too large to be represented even as a long integer. 
	 * 
	 * @param pflist
	 */
	public PrimeFactorization(PrimeFactor[] pfList)
	{
		head = new Node();
		tail = new Node();
		head.next = tail;
		tail.previous = head;

		PrimeFactorizationIterator it = iterator();
		for(PrimeFactor pf: pfList)
			it.add(pf);

		updateValue();
	}

	/**
	 * Test if a number is a prime or not. Check iteratively from 2 to the largest 
	 * integer not exceeding the square root of n to see if it divides n. 
	 * 
	 *@param n
	 *@return true if n is a prime 
	 * 		 false otherwise 
	 */
	public static boolean isPrime(long n) 
	{
		if(n < 2)
			return false;
		for(long d = 2; d*d <= n; d++)
			if(n % d == 0)
				return false;
		return true; 
	} 

	/**
	 * Multiplies this.value with another number n. You can do this in one loop: Factor n and 
	 * traverse the doubly linked list in the same time. For details refer to Section 3.1 in the 
	 * project description. Store the prime factorization of the product. Update value and size. 
	 * 
	 * @param n
	 * @throws IllegalArgumentException if n < 1
	 */
	public void multiply(long n) throws IllegalArgumentException 
	{
		if(n < 1)
			throw new IllegalArgumentException();

		for(int d = 2; d*d <= n; d++)
		{
			if(n % d == 0)
			{
				int mult = 0;
				while(n % d == 0)
				{
					n = n / d;
					mult++;
				}
				add(d, mult);
			}
		}
		if(isPrime(n))
			add((int) n, 1);
		updateValue();
	}

	/**
	 * Multiplies this.value with another number in the factorization form. Traverse both linked 
	 * lists and store the result in this list object. See Section 3.1 in the project description 
	 * for details of algorithm. 
	 * 
	 * @param pf 
	 */
	public void multiply(PrimeFactorization pf)
	{
		PrimeFactorizationIterator iter = pf.iterator();
		while(iter.hasNext())
		{
			PrimeFactor p = iter.next();
			this.add(p.prime, p.multiplicity);
		}
	}

	/**
	 * Divides this.value by n. Make updates to the list, value, size if divisible. No update 
	 * otherwise. Refer to Section 3.2 in the project description for details. 
	 * 
	 * @param n
	 * @return true if divisible 
	 * false if not divisible 
	 * @throws IllegalArgumentException if n <= 0
	 */
	public boolean dividedBy(long n) throws IllegalArgumentException
	{
		if(n <= 0)
			throw new IllegalArgumentException();
		if(this.value % n != 0)
			return false;
		if(this.value != -1 && this.value < n)
			return false;
		if(n == this.value)
		{
			clearList();
			return true;
		}
		return dividedBy(new PrimeFactorization(n));
	}

	/**
	 * Division where the divisor is represented in the factorization form. Update the linked 
	 * list of this object accordingly by removing those nodes housing prime factors that disappear 
	 * after the division. No update if this number is not divisible by pf. Algorithm details are 
	 * given in Section 3.2. 
	 * 
	 * @param pf
	 * @return	true if divisible by pf
	 * 			false otherwise
	 */
	public boolean dividedBy(PrimeFactorization pf)
	{
		// TODO
		return false; 
	}

	/**
	 * Computes the greatest common divisor (gcd) of this.value and an integer n, and return the 
	 * result as a PrimeFactor object. Calls the method Euclidean() if this.value != OVERFLOW.
	 * 
	 * It is more efficient to factorize the gcd than n, which is often much greater. 
	 * 
	 * @param n
	 * @return prime factorization of gcd
	 * @throws IllegalArgumentException if n < 1
	 */
	public PrimeFactorization gcd(long n) throws IllegalArgumentException 
	{
		if(n < 1)
			throw new IllegalArgumentException();

		PrimeFactorization pfn = new PrimeFactorization(Euclidean(value, n));
		pfn.updateValue();
		return pfn;
	}

	/**
	 * Implements the Euclidean algorithm to compute the gcd of two natural numbers m and n. 
	 * The algorithm is described in Section 4.1 of the project description. 
	 * 
	 * @param m
	 * @param n
	 * @return gcd of m and n. 
	 * @throws IllegalArgumentException if m < 1 or n < 1
	 */
	public static long Euclidean(long m, long n) throws IllegalArgumentException
	{
		if(m < 1 || n < 1)
			throw new IllegalArgumentException("both m and n must be >= 1");

		while (m != 0)
		{
			long temp = m;
			m = n % m;
			n = temp;
		}
		return n;
	}

	/**
	 * Computes the gcd of this.value and pf.value by traversing the two lists. No direct 
	 * computation involving value and pf.value. Refer to Section 4.2 in the project description 
	 * on how to proceed. 
	 * 
	 * @param pf
	 * @return prime factorization of the gcd
	 */
	public PrimeFactorization gcd(PrimeFactorization pf)
	{
		PrimeFactorization toReturn = new PrimeFactorization();
		PrimeFactorizationIterator it1 = this.iterator();
		PrimeFactorizationIterator it2 = pf.iterator();

		PrimeFactor pf1 = it1.next();
		PrimeFactor pf2 = it2.next();
		try
		{
			while(true)
			{
				if(pf1.prime == pf2.prime)
				{
					if(pf1.multiplicity > pf2.multiplicity)
						toReturn.add(pf2.prime, pf2.multiplicity);
					else
						toReturn.add(pf1.prime, pf1.multiplicity);
					pf1 = it1.next();
				}
				else if(pf1.prime > pf2.prime)
					pf2 = it2.next();
				else
					pf1 = it1.next();
			}
		}
		catch(NoSuchElementException e)
		{
			updateValue();
			return toReturn; 
		}
	}

	/**
	 * Computes the least common multiple (lcm) of this.value and the number represented by pf. 
	 * The list-based algorithm is given in Section 4.3 in the project description. 
	 * 
	 * @param pf 
	 * @return factored least common multiple 
	 */
	public PrimeFactorization lcm(PrimeFactorization pfn)
	{
		PrimeFactorization lcm = new PrimeFactorization();
		PrimeFactorizationIterator it1 = this.iterator();
		PrimeFactorizationIterator it2 = pfn.iterator();
		PrimeFactor pf1 = it1.next();
		PrimeFactor pf2 = it2.next();
		int prevIndex1 = -1, prevIndex2 = -1;
		while(it1.hasNext() && it2.hasNext())
		{
			if(pf1.prime < pf2.prime)
			{
				lcm.add(pf1.prime, pf1.multiplicity);
				if(it1.hasNext())
					pf1 = it1.next();
			}
			else if(pf1.prime > pf2.prime)
			{
				lcm.add(pf2.prime, pf2.multiplicity);
				if(it2.hasNext())
					pf2 = it2.next();
			}
			else if(pf1.prime == pf2.prime)
			{
				lcm.add(pf1.prime, Math.max(pf1.multiplicity, pf2.multiplicity));
				if(it1.hasNext())
					pf1 = it1.next();
				if(it2.hasNext())
					pf2 = it2.next();
			}
			if(it1.previousIndex() == prevIndex1 && it2.previousIndex() == prevIndex2)
				break;
			prevIndex1 = it1.previousIndex();
			prevIndex2 = it2.previousIndex();
		}

		if(it1.hasNext())
		{
//			System.out.println("ONE " + pf1);
		}
		if(it2.hasNext())
		{
//			System.out.println("TWO " + pf2);
		}
		
		lcm.updateValue();
		pfn.updateValue();
		this.updateValue();
		if(this.valueOverflow() || pfn.valueOverflow())
			lcm.value = -1;
//		return lcm; 
		//I am stuck here, trying to follow the given algorithm so I'm going to use the fact that lcm(a,b) = a * b / gcd(a,b)
		//I realize it's deviating from the spec but it's better than having nothing.
		long lcm2 = this.value * pfn.value / Euclidean(this.value, pfn.value);
		return new PrimeFactorization(lcm2);
	}

	/**
	 * Computes the least common multiple of this.value and an integer n. Construct a PrimeFactorization 
	 * object using n and then call the lcm() method above. Calls the first lcm() method. 
	 * 
	 * @param n
	 * @return factored least common multiple 
	 * @throws IllegalArgumentException if n < 1
	 */
	public PrimeFactorization lcm(long n) throws IllegalArgumentException 
	{
		if(n < 1)
			throw new IllegalArgumentException("n must be >= 1");

		return lcm(new PrimeFactorization(n)); 
	}

	/**
	 * Traverses the list to determine if p is a prime factor. 
	 * 
	 * Precondition: p is a prime. 
	 * 
	 * @param p 
	 * @return true if p is a prime factor of the number represented by this linked list
	 * false otherwise 
	 * @throws IllegalArgumentException if p is not a prime
	 */
	public boolean containsPrimeFactor(int p) throws IllegalArgumentException
	{
		if(!isPrime(p))
			throw new IllegalArgumentException("p is not prime");

		PrimeFactorizationIterator it = iterator();
		while(it.hasNext())
		{
			if(it.next().prime == p)
				return true;
		}
		return false; 
	}

	/**
	 * Adds a prime factor p of multiplicity m. Search for p in the linked list. If p is found at 
	 * a node N, add m to N.multiplicity. Otherwise, create a new node to store p and m. 
	 * 
	 * Precondition: p is a prime.
	 * 
	 * Ought to be private but made public for testing purposes.
	 * 
	 * @param p prime 
	 * @param m multiplicity
	 * @return true if m >= 1
	 * false if m < 1 
	 */
	public boolean add(int p, int m) 
	{
		if(m < 1)
			return false;

		if(containsPrimeFactor(p))
		{
			PrimeFactorizationIterator it = iterator();
			while(it.hasNext())
			{
				PrimeFactor pf = it.next();
				if(pf.prime == p)
					pf.multiplicity += m;
			}
			updateValue();
			return true;
		}

		if(size == 0 || p > tail.previous.pFactor.prime)
		{
			PrimeFactorizationIterator it = iterator();
			while(it.hasNext())
				it.next();
			it.add(new PrimeFactor(p, m));
			updateValue();
			return true;
		}

		PrimeFactorizationIterator it = iterator();	
		while(p > it.next().prime) {}
		it.previous();
		it.add(new PrimeFactor(p, m));
		updateValue();
		return true;
	}

	/**
	 * Removes m from the multiplicity of a prime p on the linked list. <br>
	 * It starts by searching for p. <br>
	 * Returns false if p is not found, and true if p is found. <br>
	 * In the latter case, let N be the node that stores p. <br>
	 * If N.multiplicity > m, subtracts m from N.multiplicity. <br>
	 * If N.multiplicity <= m, removes the node N. <br> <br>
	 * 
	 * Precondition: p is a prime.
	 * 
	 * @param p
	 * @param m
	 * @return true when p is found. false when p is not found.
	 * @throws IllegalArgumentException if m < 1
	 */
	public boolean remove(int p, int m) throws IllegalArgumentException
	{
		if(m < 1)
			throw new IllegalArgumentException("m must be >= 1");
		if(!containsPrimeFactor(p))
			return false;

		PrimeFactorizationIterator it = iterator();
		while(it.hasNext())
		{
			PrimeFactor pf = it.next();
			if(pf.prime == p)
			{
				if(pf.multiplicity > m)
					pf.multiplicity -= m;
				else // pf.multiplicity <= m
					it.remove();
				updateValue();
				return true;
			}
		}
		System.out.println("this shouldn't ever happen");
		return true; 
	}

	/**
	 * @return size of the list
	 */
	public int size() 
	{
		return size; 
	}

	/**
	 * Writes out the list as a factorization in the form of a product. Represents exponentiation 
	 * by a caret. For example, if the number is 5814, the returned string would be printed out 
	 * as "2 * 3^2 * 17 * 19". 
	 */
	@Override 
	public String toString()
	{
		String s = "";
		PrimeFactorizationIterator iter = iterator();

		boolean first = true;
		while(iter.hasNext())
		{
			if(!first)
				s += " * ";
			first = false;
			s += iter.next().toString();
		}
		if(size == 0)
			s = "1";
		return s; 
	}

	/**
	 * @return true if this PrimeFactorization is representing a value that is too large to be within long's range. e.g. 999^999. false otherwise.
	 */
	public boolean valueOverflow() {
		return value == OVERFLOW;
	}

	/**
	 * @return value represented by this PrimeFactorization, or -1 if valueOverflow()
	 */
	public long value() {
		return value;
	}

	public PrimeFactor[] toArray() {
		PrimeFactor[] arr = new PrimeFactor[size];
		int i = 0;
		for(PrimeFactor pf : this)
			arr[i++] = pf;
		return arr;
	}

	@Override
	public PrimeFactorizationIterator iterator()
	{
		return new PrimeFactorizationIterator();
	}

	/**
	 * Doubly-linked node type for this class.
	 */
	private class Node
	{
		public PrimeFactor pFactor;
		public Node next;
		public Node previous;

		public Node() {}

		/**
		 * Precondition: p is a prime
		 * 
		 * @param p	 prime number 
		 * @param m multiplicity 
		 * @throws IllegalArgumentException if m < 1 
		 */
		public Node(int p, int m) throws IllegalArgumentException 
		{
			if(m < 1)
				throw new IllegalArgumentException("m must be >= 1");
			pFactor = new PrimeFactor(p, m);
		} 

		/**
		 * Constructs a node over a provided PrimeFactor object. 
		 * 
		 * @param pf
		 * @throws IllegalArgumentException
		 */
		public Node(PrimeFactor pf) 
		{
			if(pf == null || pf.multiplicity < 1 || !isPrime(pf.prime))
				throw new IllegalArgumentException();

			pFactor = pf.clone();
		}


		/**
		 * Printed out in the form: prime + "^" + multiplicity. For instance "2^3". 
		 */
		@Override
		public String toString() 
		{
			return pFactor.toString();
		}
	}

	private class PrimeFactorizationIterator implements ListIterator<PrimeFactor>
	{
		// Class invariants: 
		// 1) logical cursor position is always between cursor.previous and cursor
		// 2) after a call to next(), cursor.previous refers to the node just returned 
		// 3) after a call to previous() cursor refers to the node just returned 
		// 4) index is always the logical index of node pointed to by cursor

		private Node cursor;
		private Node pending = null;
		private int index = 0;

		/**
		 * Default constructor positions the cursor before the smallest prime factor.
		 */
		public PrimeFactorizationIterator()
		{
			cursor = head.next;
		}

		@Override
		public boolean hasNext()
		{
			return index < size;
		}

		@Override
		public boolean hasPrevious()
		{
			return index > 0;
		}

		@Override 
		public PrimeFactor next() 
		{
			if(!hasNext())
				throw new NoSuchElementException();
			index++;

			cursor = cursor.next;
			pending = cursor.previous;
			return cursor.previous.pFactor;
		}

		@Override
		public PrimeFactor previous() 
		{
			if(cursor.previous == null)
				throw new NoSuchElementException();
			index--;
			cursor = cursor.previous;
			pending = cursor;
			return cursor.pFactor;
		}

		/**
		 * Removes the prime factor returned by next() or previous()
		 * 
		 * @throws IllegalStateException if pending == null 
		 */
		@Override
		public void remove() throws IllegalStateException
		{
			if(pending == null)
				throw new IllegalStateException("pending should not be null");

			boolean saveCursor = cursor == pending;
			Node n = cursor.previous;

			unlink(pending);
			pending = null;

			if(saveCursor)
				cursor = n.next;

			size--;
			updateValue();
		}

		/**
		 * Adds a prime factor at the cursor position. The cursor is at a wrong position 
		 * in either of the two situations below: 
		 * 
		 * WRONG a) pf.prime < cursor.previous.pFactor.prime if cursor.previous != null. 
		 * WRONG b) pf.prime > cursor.pFactor.prime if cursor != null. 
		 * 
		 * Take into account the possibility that pf.prime == cursor.pFactor.prime. 
		 * 
		 * Precondition: pf.prime is a prime. 
		 * 
		 * @param pf 
		 * @throws IllegalArgumentException if the cursor is at a wrong position. 
		 */
		@Override
		public void add(PrimeFactor pf) throws IllegalArgumentException 
		{
			if(cursor.previous != head && cursor.previous.pFactor.prime >= pf.prime)
				throw new IllegalArgumentException("Illegal add: previous prime >= given prime");
			if(cursor != tail && cursor.pFactor.prime <= pf.prime)
				throw new IllegalArgumentException("Illegal add: next prime <= given prime");

			if(cursor != null && cursor.pFactor != null && pf.prime == cursor.pFactor.prime)
				throw new IllegalArgumentException("already have a node with that prime number");

			link(cursor.previous, new Node(pf));
			size++;
			index++;
			updateValue();
		}

		@Override
		public int nextIndex() 
		{
			return index;
		}

		@Override
		public int previousIndex() 
		{
			return index - 1;
		}

		@Deprecated
		@Override
		public void set(PrimeFactor pf)
		{
			throw new UnsupportedOperationException(getClass().getSimpleName() + " does not support set method");
		}

		public void printDebugInfo()
		{
			System.out.println("next cursor index: " + nextIndex());
			System.out.println("cursor: " + cursor.pFactor);
			System.out.println("pending: " + pending);
			System.out.println("size: " + size);
			System.out.println("this: " + PrimeFactorization.this.toString());
			System.out.println();
		}
	}

	/**
	 * Inserts toAdd into the list after current without updating size.
	 * 
	 * Precondition: current != null, toAdd != null
	 */
	private void link(Node current, Node toAdd)
	{
		toAdd.previous = current;
		toAdd.next = current.next;
		current.next.previous = toAdd;
		current.next = toAdd;
	}

	/**
	 * Removes toRemove from the list without updating size.
	 */
	private void unlink(Node toRemove)
	{
		toRemove.previous.next = toRemove.next;
		toRemove.next.previous = toRemove.previous;
	}

	/**
	 * Remove all the nodes in the linked list except the two dummy nodes.
	 * Made public for testing purposes. Ought to be private otherwise.
	 */
	public void clearList()
	{
		link(head, tail);
		size = 0;
		updateValue();
	}

	/**
	 * Multiply the prime factors (with multiplicities) out to obtain the represented integer. 
	 * Use Math.multiply(). If an exception is thrown, assign OVERFLOW to the instance variable value. 
	 * Otherwise, assign the multiplication result to the variable. 
	 */
	private void updateValue()
	{
		value = 1;
		try
		{
			for(PrimeFactor p: this)
			{
				value = Math.multiplyExact(value, (long) Math.pow(p.prime, p.multiplicity));
			}
		}
		catch(ArithmeticException e) 
		{
			value = OVERFLOW;
		}
	}
}
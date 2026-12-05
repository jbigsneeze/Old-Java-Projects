package edu.iastate.cs228.hw3.misc;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.NoSuchElementException;

import org.junit.Before;
import org.junit.Test;

import edu.iastate.cs228.hw3.PrimeFactor;
import edu.iastate.cs228.hw3.PrimeFactorization;

/**
 * Tests the inner PrimeFactorizationIterator class
 * 
 * Make sure you add the following code to your PrimeFactorization class!
 * (just for testing -- afterwards you can remove it)
 * All it does is allows you to access the methods from the private inner class.
 * 
 * 
	public class iPFI extends PrimeFactorizationIterator {
		public iPFI() {
			super();
		}
		
		public boolean hasNext() {
			return super.hasNext();
		}
		
		public boolean hasPrevious() {
			return super.hasPrevious();
		}
		
		public void remove() {
			super.remove();
		}
		
		public void add(PrimeFactor pf) {
			super.add(pf);
		}
		
		public int nextIndex() {
			return super.nextIndex();
		}
		
		public int previousIndex() {
			return super.previousIndex();
		}
	}
	
	public iPFI iIterator() {
		return new iPFI();
	}
 * 
 * 
 * @author Nathan Karasch (nkarasch@iastate.edu)
 *
 */
/*public class PrimeFactorizationIteratorTest {
	
	PrimeFactorization pf;
	PrimeFactorization.iPFI iter;
	
	@Before
	public void before() {
		pf = new PrimeFactorization(25480); // 2^3 * 5 * 7^2 * 13
		iter = pf.iIterator();
	}
	
	// Also tests nextIndex()
	@Test
	public void testNext() {
		assertEquals(0, iter.nextIndex());
		assertTrue(iter.hasNext());
		
		PrimeFactor f = iter.next();
		assertEquals("2^3", f.toString());
		iter.next();
		iter.next();
		f = iter.next();
		assertEquals("13", f.toString());
		assertEquals(4, iter.nextIndex());
		assertFalse(iter.hasNext());
	}
	
	@Test(expected = NoSuchElementException.class)
	public void testNextWithException() throws NoSuchElementException {
		while (iter.hasNext()) {
			iter.next();
		}
		iter.next();  // This one should throw exception
	}
	
	// Also tests previousIndex()
	@Test
	public void testPrevious() {
		while (iter.hasNext()) {
			iter.next();
		}
		
		assertEquals(3, iter.previousIndex());
		assertTrue(iter.hasPrevious());
		
		PrimeFactor f = iter.previous();
		assertEquals("13", f.toString());
		iter.previous();
		iter.previous();
		f = iter.previous();
		assertEquals("2^3", f.toString());
		assertEquals(-1, iter.previousIndex());
		assertFalse(iter.hasPrevious());
	}
	
	@Test(expected = NoSuchElementException.class)
	public void testPreviousWithException() throws NoSuchElementException {
		iter.previous();
	}
	
	@Test
	public void testRemove() {
		iter.next();
		iter.remove();
		assertEquals("5 * 7^2 * 13", pf.toString());
	}
	
	@Test(expected = IllegalStateException.class)
	public void testRemoveWithException() throws IllegalStateException {
		iter.next();
		iter.remove();
		iter.remove();  // Should throw exception here.
	}

	@Test
	public void testAdd() {
		iter.next();
		iter.add(new PrimeFactor(3, 2));
		PrimeFactor f = iter.next();
		assertEquals("5", f.toString());
		iter.next();
		iter.add(new PrimeFactor(13, 3));
		assertEquals("2^3 * 3^2 * 5 * 7^2 * 13^4", pf.toString());
	}

	@Test(expected = IllegalArgumentException.class)
	public void testAddWithException1() throws IllegalArgumentException {
		iter.add(new PrimeFactor(7, 1));
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testAddWithException2() throws IllegalArgumentException {
		iter.next();
		iter.next();
		iter.next();
		iter.add(new PrimeFactor(3, 2));
	}

	@Test(expected = UnsupportedOperationException.class)
	public void testSetException() throws UnsupportedOperationException {
		iter.next();
		iter.set(new PrimeFactor(3, 1));
	}
}*/
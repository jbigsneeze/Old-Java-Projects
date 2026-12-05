package eb.util;

import java.util.ArrayList;
import java.util.Arrays;

public class Util<E>
{
	@SuppressWarnings("unchecked")
	public ArrayList<E> randomizeArray(ArrayList<E> arrayList)
	{
		E[] array = (E[]) arrayList.toArray();
		int size = array.length;
		int half = size/2;
		int rest = size - half;
		E[] left = (E[]) new Object[half];
		E[] right = (E[]) new Object[rest];
		
		for(int i = 0; i < half; i++) // populate left half
			left[i] = array[i];
		for(int i = 0; i < rest; i++) // populate right half
			right[i] = array[half + i];
		
		E[] array0 = array.clone();
		for(int i = 0; i < rest; i++)
			array0[i*2] = right[i];
		for(int i = 0; i < half; i++)
			array0[i*2 + 1] = left[i];
		
		ArrayList<E> list = new ArrayList<>();
		list.addAll(Arrays.asList(array0));
		return null;
	}
}
package cct;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Transposer
{
	private UI ui;
	private boolean sharps = false;
	
	public Transposer()
	{
		ui = new UI(this);
	}

	void setSharps(boolean sharps)
	{
		this.sharps = sharps;
		transpose(0);
	}
	
	private static ArrayList<Integer> getIndices(StringBuilder lyricsAndChords)
	{
		TextReader reader = new TextReader(lyricsAndChords.toString().split("\n"));
		ArrayList<Integer> indices = new CircularList<>();
		
		//iterate through all keys
		for(String key: Arrays.asList(Key.ALL_KEYS))
		{
			int cursor = 0;
			for(int index = 0; index >= 0;)
			{
				index = lyricsAndChords.indexOf(key, cursor);
				if(index >= 0)
				{
					if(reader.isChord(index))
						indices.add(index);
					cursor = index + 1;
				}
			}
		}
		indices.sort(new Comparator<Integer>()
		{
			@Override
			public int compare(Integer i0, Integer i1)
			{
				return i0 - i1;
			}
		});
		return indices;
	}

	private static int[][] getChordIndices(StringBuilder lyricsAndChords)
	{
		ArrayList<Integer> chordIndices = getIndices(lyricsAndChords);
		
		//copy data to array, with length data in 2nd column
		int count = chordIndices.size();
		for(int i = 0; i < chordIndices.size(); i++)
		{
			int thisInt = chordIndices.get(i);
			int nextInt = chordIndices.get(i+1);
			if(thisInt == nextInt)
				count--;
		}
		int[][] indices = new int[count][2];
//		System.out.println("indices length: " + indices.length);
		for(int i = 0; i < indices.length; i++)
		{
//			System.out.println("iteration: " + i);
			indices[i][0] = chordIndices.get(i);
			indices[i][1] = 1;
			
			int thisInt = chordIndices.get(i);
			int nextInt = chordIndices.get(i+1); 
			if(thisInt == nextInt)
			{
				indices[i][1] = 2;
				chordIndices.remove(i);
			}
		}
//		debugPrint(indices);		
		return indices;
		
	}
	
	//overwrite white space to keep chords at same positions
	void transpose(int amount)
	{
		StringBuilder lyricsAndChords = new StringBuilder(ui.getEditorText());
		int[][] indices = getChordIndices(lyricsAndChords);
		
		for(int i = 0; i < indices.length; i++)
		{
			int start = indices[i][0];
			int end = indices[i][0] + indices[i][1];
			int length = lyricsAndChords.length();
			String firstStr = lyricsAndChords.substring(start, end);
			String transStr = Key.transpose(firstStr, amount, sharps);
//			System.out.printf("start: %d\nend: %d\nfirstStr: %s\ntransStr: %s\n\n",
//				start, end, firstStr, transStr);
			lyricsAndChords.replace(start, end, transStr);

			//updating indices from net character gain/loss
			if(indices.length > i + 1)
			{
				if(lyricsAndChords.length() > length)
					for(int j = i + 1; j < indices.length; j++)
						indices[j][0]++;
				else if(lyricsAndChords.length() < length)
					for(int j = i + 1; j < indices.length; j++)
						indices[j][0]--;
			}
		}
		ui.setEditorText(lyricsAndChords.toString());
	}
	
	public static void main(String[] args)
	{
		new Transposer().toString();
		
		
	}
}
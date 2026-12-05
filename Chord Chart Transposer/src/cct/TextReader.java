package cct;

/*
+ number of capitals
- number of characters
+ average word length
- amount of whitespace
- comparison to adjacent lines
+ "Chorus"
 */

/**
 * This class determines whether lines of a song sheet
 * are comprised of lyrics or of chords.
 */
public class TextReader
{
	private String[] lines;
	private int[] doubtScores;
	private final int doubtThreshold = 15;
	
	public TextReader(String[] lines)
	{
		//how much this TextReader doubts that lines consist of chords
		doubtScores = new int[lines.length];
		this.lines = lines;

//		useIllegalCapitals(100);
//		useUpperCaseDensity(20);
	}
	
	private void useIllegalCapitals(int doubt)
	{
		for(int i = 0; i < lines.length; i++)
		{
			if(lines[i].contains("Chorus"))
			{
				doubtScores[i] += 100;
				continue;
			}
			for(char c: lines[i].toCharArray())
				if(Character.isUpperCase(c) && c > Integer.valueOf('G'))
				{
					doubtScores[i] += doubt;
					break;
				}
		}
	}

	/*			   _______________
	 * 			  |          _ 
	 *            | SUM (x - x)^2
	 * stdev =    | -------------
	 * 		    \ |    (n - 1)
	 * 		     \|
	 */
	/**
	 * Calculates the standard deviation and the mean of a data set. This method
	 * first checks for {@code NaN} values and then calculates on a cleaned version of the array.
	 * @param data
	 * @return an array containing the standard deviation and the mean of the data set
	 */
	public static double[] standardDeviation(double[] data)
	{
		int n = 0;
		for(double d: data)
			if(Double.isNaN(d))
				n++;
		double[] cleanData = new double[data.length - n];
//		System.out.println("\nclean:");
		n = 0;
		for(int i = 0; i < data.length; i++)
		{
			if(!Double.isNaN(data[i]))
				cleanData[i-n] = data[i];
			else
				n++;
		}
		
		double sum = 0;
		for(double d: cleanData)
			sum += d;
		double mean = sum / cleanData.length;
		sum = 0;
		for(int i = 0; i < cleanData.length; i++)
			sum += Math.pow(cleanData[i] - mean, 2);
		return new double[] {Math.sqrt(sum / (cleanData.length - 1)), mean};
	}
	
	private void useUpperCaseDensity(int doubt)
	{
		int[] charCounts = new int[lines.length];
		int[] upperCaseCounts = new int[lines.length];
		double[] upperCaseDensities = new double[lines.length];
		for(int i = 0; i < lines.length; i++)
		{
			for(char c: lines[i].toCharArray())
			{
				if(Character.isUpperCase(c))
					upperCaseCounts[i]++;
				if(!Character.isWhitespace(c))
					charCounts[i]++;
			}
			upperCaseDensities[i] = upperCaseCounts[i] / (double) charCounts[i];
//			System.out.println(upperCaseDensities[i]);
		}
		double[] stats = standardDeviation(upperCaseDensities);
		double stdev = stats[0];
		double mean = stats[1];
		
		for(int i = 0; i < lines.length; i++)
			if(upperCaseDensities[i] < mean)
				doubtScores[i] += doubt;
	}
	
	private void useWordLength()
	{
		//using average word length
		double[] averageWordLengths = new double[lines.length];
		for(int i = 0; i < lines.length; i++)
		{
			String[] words = lines[i].trim().split("\\s+");
//			System.out.println("number of words: " + words.length);
			int wordLengths = 0;
			for(String word: words)
			{
				wordLengths += word.length();
//				System.out.print(word + " ");
			}
			if(words.length > 0)
				averageWordLengths[i] = wordLengths / (double) words.length;
			System.out.printf("%.1f\n", averageWordLengths[i]);
//			System.out.printf("%2d  %.1f\n", i+1, averageWordLengths[i]);
		}
	}
	
	private void useNumCharsInLine()
	{
		int[] lineChars = new int[lines.length];
		for(int i = 0; i < lines.length; i++)
		{
			for(char c: lines[i].toCharArray())
			{
				if(!Character.isWhitespace(c))
					lineChars[i]++;
			}
			System.out.println(lineChars[i]);
		}
	}
	
	public boolean isChord(int index)
	{
		int lineLengths = 0;
		for(int i = 0; i < lines.length; i++)
		{
			lineLengths += lines[i].length();
			if(index <= lineLengths)
			{
				//now, index is on line number i
				if(doubtScores[i] < doubtThreshold)
					return true;
				else
					return false;
			}
		}
		
		System.err.println("This should never happen in TextReader.isChord()");
		return false;
	}
	
	private void debugPrint()
	{
		for(int i = 0; i < doubtScores.length; i++)
			System.out.printf("%2d %d\n",i+1,doubtScores[i]);
	}
	
	/*
	public static void main(String[] args) throws IOException
	{
		File[] files = new File("C:\\Users\\Joshua\\Documents\\Worship Songs\\txt").listFiles();
		int songNum = 10;
		System.out.println(files[songNum].getName());
		Scanner scanner = new Scanner(files[songNum]);
		ArrayList<String> lines = new ArrayList<>();
		while(scanner.hasNextLine())
			lines.add(scanner.nextLine());
		
//		TextReader tr = new TextReader(lines.toArray(new String[]{}));
		TextReader tr = new TextReader(new String[]{
			"hello G",
			"my",
			"namE",
			"is",
			"L",
			""
		});
		
		scanner.close();
	}*/
}

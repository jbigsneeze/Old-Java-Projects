package cct;

public class Key
{
	/*
	 * Cm
	 * Cm7
	 * Cmaj7
	 * Cdim
	 * Csus
	 * C2
	 * C6
	 * C7
	 * C9
	 */
	public static final String[] ALL_KEYS = {
		"A","A#","Bb","B","C","C#","Db","D","D#","Eb","E","F","F#","Gb","G","G#","Ab"};
	
	static CircularList<String> sharpKeys = new CircularList<>();
	static CircularList<String> flatKeys = new CircularList<>();
	static
	{
		sharpKeys.add("A");
		sharpKeys.add("A#");
		sharpKeys.add("B");
		sharpKeys.add("C");
		sharpKeys.add("C#");
		sharpKeys.add("D");
		sharpKeys.add("D#");
		sharpKeys.add("E");
		sharpKeys.add("F");
		sharpKeys.add("F#");
		sharpKeys.add("G");
		sharpKeys.add("G#");

		flatKeys.add("A");
		flatKeys.add("Bb");
		flatKeys.add("B");
		flatKeys.add("C");
		flatKeys.add("Db");
		flatKeys.add("D");
		flatKeys.add("Eb");
		flatKeys.add("E");
		flatKeys.add("F");
		flatKeys.add("Gb");
		flatKeys.add("G");
		flatKeys.add("Ab");
	}
	
	public static String transpose(String key, int amount, boolean sharp)
	{
		if(!sharpKeys.contains(key) && !flatKeys.contains(key))
		{
			System.err.println("Bad key format: " + key);
			return null;
		}
//		amount /= Math.abs(amount); //limit key changes to one half-step at a time
		int i = (sharpKeys.indexOf(key) != -1) ? sharpKeys.indexOf(key) : flatKeys.indexOf(key);
		if(sharp)
			return sharpKeys.get(i + amount);
		else
			return flatKeys.get(i + amount);
	}
}

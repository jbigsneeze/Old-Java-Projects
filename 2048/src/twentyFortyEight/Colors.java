package twentyFortyEight;

import java.awt.Color;
import java.util.HashMap;

public final class Colors
{
	public static final Color DARK_TEXT = new Color(119,110,101);
	public static final Color LIGHT_TEXT = new Color(249,246,242);
	public static final Color BACKGROUND = new Color(187,173,160);
	public static final Color EMPTY = new Color(205,193,180);


	private final static HashMap<Integer, Color> colorMap;
	static
	{
		colorMap = new HashMap<>();
		colorMap.put(0,    new Color(205,193,180));
		colorMap.put(2,    new Color(237,224,200));
		colorMap.put(4,    new Color(237,224,200));
		colorMap.put(8,    new Color(242,177,121));
		colorMap.put(16,   new Color(245,149,99));
		colorMap.put(32,   new Color(246,124,95));
		colorMap.put(64,   new Color(246,94,59));
		colorMap.put(128,  new Color(237,207,114));
		colorMap.put(256,  new Color(237,204,97));
		colorMap.put(512,  new Color(237,200,80));
		colorMap.put(1024, new Color(237,197,63));
		colorMap.put(2048, new Color(237,194,46));
		colorMap.put(4096, new Color(60,58,50));
	}

	public static Color getColor(int num)
	{
		if(num > 4096)
			return colorMap.get(4096);
		return colorMap.get(num);
	}
}
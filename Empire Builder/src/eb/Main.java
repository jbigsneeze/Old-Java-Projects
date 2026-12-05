package eb;

//import java.awt.Font;
//import java.awt.GraphicsEnvironment;

public class Main
{
	public static void main(String[] args)
	{
		//TODO player[], not string[]
		EBuilder eb = new EBuilder(new String[]{
			"Bob",
//			"Frank",
//			"George",
//			"Henry",
		}, 200);
		eb.run();
//		Font[] fonts = GraphicsEnvironment.getLocalGraphicsEnvironment().getAllFonts();
//		for(Font f : fonts)
//			System.out.println(f);
	}
}
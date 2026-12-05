package ewtetris;

import javax.swing.*;

import java.awt.*;

public class TetrisColors extends JPanel
{
    public static final Color li = new Color(0, 240, 239);
    public static final Color bo = new Color(241, 240, 0);
    public static final Color ja = new Color(0, 0, 240);
    public static final Color el = new Color(242, 159, 1);
    public static final Color es = new Color(1, 240, 0);
    public static final Color ze = new Color(240, 0, 1);
    public static final Color te = new Color(159, 0, 240);

    public TetrisColors()
	{
    	setPreferredSize(new Dimension(700, 100));
	}
    
    @Override
    protected void paintComponent(Graphics g)
    {
    	super.paintComponent(g);
    	int x = 0;
    	g.setColor(li);
    	g.fillRect(x, 0, 100, 100);
    	g.setColor(bo);
    	g.fillRect(x += 100, 0, 100, 100);
    	g.setColor(ja);
    	g.fillRect(x += 100, 0, 100, 100);
    	g.setColor(el);
    	g.fillRect(x += 100, 0, 100, 100);
    	g.setColor(es);
    	g.fillRect(x += 100, 0, 100, 100);
    	g.setColor(ze);
    	g.fillRect(x += 100, 0, 100, 100);
    	g.setColor(te);
    	g.fillRect(x += 100, 0, 100, 100);
    }
    
    public static void printArray(float[] arr)
    {
    	System.out.print(arr[0]*360 + " ");
    	System.out.print(arr[1] + " ");
    	System.out.println(arr[2]*2 - 1);
    }

	public static void main(String[] args)
	{
		JFrame f = new JFrame();
		f.add(new TetrisColors());
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.pack();
		f.setLocationRelativeTo(null);
		f.setVisible(true);
		
		printArray(Color.RGBtoHSB(li.getRed(), li.getGreen(), li.getBlue(), null));
		printArray(Color.RGBtoHSB(bo.getRed(), bo.getGreen(), bo.getBlue(), null));
		printArray(Color.RGBtoHSB(ja.getRed(), ja.getGreen(), ja.getBlue(), null));
		printArray(Color.RGBtoHSB(el.getRed(), el.getGreen(), el.getBlue(), null));
		printArray(Color.RGBtoHSB(es.getRed(), es.getGreen(), es.getBlue(), null));
		printArray(Color.RGBtoHSB(ze.getRed(), ze.getGreen(), ze.getBlue(), null));
		printArray(Color.RGBtoHSB(te.getRed(), te.getGreen(), te.getBlue(), null));
	}
}
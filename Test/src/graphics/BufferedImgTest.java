package graphics;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

@SuppressWarnings("serial")
public class BufferedImgTest extends JPanel
{
	public static final int PANEL_SIZE = 992;
	
	private BufferedImage img = new BufferedImage(PANEL_SIZE, PANEL_SIZE, BufferedImage.TYPE_INT_ARGB);
	private int[] pixels  = new int[img.getWidth()*img.getHeight()];;
	
 	public BufferedImgTest()
	{
		setPreferredSize(new Dimension(PANEL_SIZE, PANEL_SIZE));
	}
	
	@Override
	public void paint(Graphics g)
	{
		long startTime = System.nanoTime();
		
		
		
		Graphics2D g2d = (Graphics2D) g;
		g2d.drawRect(100, 10, 400, 300);
		
		// Draw on the pixels
		for(int y = 5; y < 20; y++)
		{
			for(int x = 200; x < 250; x++)
			{
				pixels[y*PANEL_SIZE + x] = 0xFF00FFFF;
			}
		}

		img.getRaster().setDataElements(0, 0, PANEL_SIZE, PANEL_SIZE, pixels);
		g2d.drawImage(img, 0, 0, null);
		
		
		
		long endTime = System.nanoTime();
		System.out.printf("Time:          %.3f\n", (endTime - startTime) / 1000000000.0);
		System.out.println();
	}

	public static void main(String[] args)
	{
		JFrame frame = new JFrame();
		frame.setContentPane(new BufferedImgTest());
		frame.pack();
		frame.addKeyListener(new KeyAdapter()
		{
			@Override
			public void keyPressed(KeyEvent e)
			{
				if(e.getKeyCode() == KeyEvent.VK_ESCAPE)
					System.exit(0);
			}
		});
		frame.setLocation(4200, 975);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	}
}

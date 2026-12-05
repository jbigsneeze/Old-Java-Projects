package eb.gameComponent.board;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JDialog;

import eb.Player;

public final class UI
{
	public static final BufferedImage USA_MAP;
	public static final BufferedImage[] CITIES = new BufferedImage[3];
	public static final BufferedImage MISSION_CARD_FRONT;

	static
	{
		USA_MAP = readImage("resources/images/tempbackground4.png");
		CITIES[0] = readImage("resources/images/small city.png");
		CITIES[1] = readImage("resources/images/medium city.png");
		CITIES[2] = readImage("resources/images/major city.png");
		MISSION_CARD_FRONT = readImage("resources/images/mission card front scaled.png");
	}

	private static BufferedImage readImage(String path)
	{
		BufferedImage img = null;
		try	{
			File file = new File(path);
			if(!file.exists())
				throw new FileNotFoundException(path + "was not found!");
			img = ImageIO.read(file);
		} catch (IOException e)	{
			showErrorMessage(e.getMessage());
			System.exit(1);
		}
		return img;
	}

	public static void setupUI(Player[] party)
	{
		Frame frame = UIBuilder.buildFrame(party);
		frame.addKeyListener(new InputListener());
		
		//TODO move to appropriate helper method
		Canvas canvas = new Canvas()
		{
			String byCommodity = "BAUXITE";
			String byCity = "BIRMINGHAM";
			String toDraw = byCommodity;
			
			{
				setPreferredSize(new Dimension(800,600));
				addMouseListener(new MouseAdapter()
				{
					@Override
					public void mouseClicked(MouseEvent e)
					{
						if(toDraw == byCommodity)
							toDraw = byCity;
						else
							toDraw = byCommodity;
						repaint();
					}
				});
			}
			
			@Override
			public void paint(Graphics g)
			{
				super.paint(g);
				Graphics2D g2d = (Graphics2D) g;
				g2d.drawString(toDraw, 20, 20);
			}
		};
		JDialog jd = new JDialog(frame, "Loads Available", true);
		jd.add(canvas);
		jd.pack();
		jd.setLocationRelativeTo(frame);
//		jd.setVisible(true);
	}
	
	public static void showErrorMessage(String msg) //TODO
	{
		System.out.println(msg);
//		JOptionPane.showMessageDialog(
//			board.getTopLevelAncestor(), msg, "Error", JOptionPane.ERROR_MESSAGE);
	}

	private static final class InputListener extends KeyAdapter
	{
		@Override
		public void keyPressed(KeyEvent e)
		{
			int code = e.getKeyCode();
			if(code == KeyEvent.VK_ESCAPE)
			{
				//TODO
				System.exit(0);
			}
		}
	}
}
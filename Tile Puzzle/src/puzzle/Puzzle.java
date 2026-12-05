package puzzle;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

@SuppressWarnings("serial")
public final class Puzzle extends JPanel implements MouseListener, ActionListener
{
	private String imgPath;
	private int width, height, x, y;
	private final int tileWidth, tileHeight, numTiles, edgeTiles;
	private Tile[][] tiles;
	private Point blank, slideDirection;
	private Timer tileSlide;

	private Puzzle(String path, int edgeTiles)
	{
		imgPath = path;

		this.edgeTiles = edgeTiles;
		numTiles = edgeTiles * edgeTiles;

		tileSlide = new Timer(20, this);
		BufferedImage image = readImage(imgPath);

		width = image.getWidth();
		height = image.getHeight();
		width -= width % 4;
		height -= height % 4;
		tileWidth = width / edgeTiles;
		tileHeight = height / edgeTiles;
		tiles = new Tile[edgeTiles][edgeTiles];
		blank = new Point((edgeTiles - 1), (edgeTiles - 1));

		for(int y = 0; y < edgeTiles; y++)
		{
			for(int x = 0; x < edgeTiles; x++)
			{
				tiles[y][x] = new Tile();
				tiles[y][x].setImg(image.getSubimage(x * tileWidth, y * tileHeight, tileWidth - 1, tileHeight - 1));
				tiles[y][x].setLoc(new Point(x * tileWidth, y * tileHeight));
			}
		}
		tiles[edgeTiles - 1][edgeTiles - 1].setImg(null);

		jumble();
		setPreferredSize(new Dimension(width, height));
		addMouseListener(this);
	}

	private static BufferedImage readImage(String imgPath)
	{
		BufferedImage image = null;
		try
		{
			image = (ImageIO.read(new File(imgPath)));
		}
		catch(IOException e)
		{
			System.out.println("Image not found:\n" + imgPath);
			System.exit(1);
		}

		return image;
	}

	private void jumble()
	{
		Random r = new Random();

		for(int i = 0; i < numTiles * 3; i++)
		{
			int x1 = r.nextInt(edgeTiles);
			int x2 = r.nextInt(edgeTiles);
			int y1 = r.nextInt(edgeTiles);
			int y2 = r.nextInt(edgeTiles);
			if(x1 == edgeTiles - 1 && y1 == edgeTiles - 1) continue;
			if(x2 == edgeTiles - 1 && y2 == edgeTiles - 1) continue;

			BufferedImage temp = tiles[y1][x1].getImg();
			tiles[y1][x1].setImg(tiles[y2][x2].getImg());
			tiles[y2][x2].setImg(temp);
		}
	}

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		for(int y = 0; y < edgeTiles; y++)
		{
			for(int x = 0; x < edgeTiles; x++)
			{
				Point p = tiles[y][x].getLoc();
				g.drawImage(tiles[y][x].getImg(), p.x, p.y, null);
			}
		}
	}

	@Override
	public void mouseClicked(MouseEvent arg0) {}

	@Override
	public void mouseEntered(MouseEvent arg0) {}

	@Override
	public void mouseExited(MouseEvent arg0) {}

	@Override
	public void mousePressed(MouseEvent e)
	{
		x = e.getX() / tileWidth;
		y = e.getY() / tileHeight;

		if(!isAdjacent(blank, new Point(x, y))) return;

		tileSlide.start();
		removeMouseListener(this);
	}

	@Override
	public void mouseReleased(MouseEvent arg0) {}

	private boolean isAdjacent(Point bla, Point cli)
	{
		if(bla.x == cli.x && bla.y == cli.y + 1) // click above blank
		{
			slideDirection = new Point(0, 1);
			return true;
		}
		if(bla.x == cli.x && bla.y == cli.y - 1) // click below blank
		{
			slideDirection = new Point(0, -1);
			return true;
		}
		if(bla.y == cli.y && bla.x == cli.x + 1) // click left of blank
		{
			slideDirection = new Point(1, 0);
			return true;
		}
		if(bla.y == cli.y && bla.x == cli.x - 1) // click right of blank
		{
			slideDirection = new Point(-1, 0);
			return true;
		}

		return false;
	}

	private void swapImages()
	{
		tiles[blank.y][blank.x].setImg(tiles[y][x].getImg());
		blank.setLocation(x, y);
		tiles[blank.y][blank.x].setImg(null);

		repaint();
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		int xSpeed = width / 30;
		int ySpeed = height / 30;
		int dx = xSpeed * slideDirection.x;
		int dy = ySpeed * slideDirection.y;
		Point newPoint = new Point(tiles[y][x].getLoc().x + dx, tiles[y][x].getLoc().y + dy);
		tiles[y][x].setLoc(newPoint);

		boolean enoughX = tileWidth < Math.abs(tiles[y][x].getLoc().x - x * tileWidth);
		boolean enoughY = tileHeight < Math.abs(tiles[y][x].getLoc().y - y * tileHeight);
		if(enoughX || enoughY)
		{
			tileSlide.stop();
			tiles[y][x].setLoc(new Point(x * tileWidth, y * tileHeight));
			swapImages();
			addMouseListener(this);
		}
		repaint();
	}

	public static void main(String[] args)
	{
		JFrame frame = new JFrame();
		Puzzle p = new Puzzle("C:\\Users\\Joshua\\Pictures\\people\\Hannah\\IMG_3904.JPG", 4);

		frame.add(p);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setTitle("♫");
		frame.setResizable(false);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
}
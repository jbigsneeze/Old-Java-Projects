package newtetris.main;

import static newtetris.util.Util.getPieceFromID;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

import newtetris.pieces.Piece;

/**
 * The user interface for Tetris.
 * @author Joshua Bicknese
 */
public class UI
{
	/**
	 * The diameter of a square in pixels.
	 */
	public static final int SQUARE_SIZE = 40;
	private TetrisCanvas canvas;
	private JPanel sidePanel;
	private Piece nextp = null;
	private BufferedImage[] imgs = new BufferedImage[7];

	/**
	 * Constructs a user interface object.
	 * @param game - the {@code Game} this {@code UI} draws from
	 */
	public UI(Game game)
	{
		loadImg(new String[]
		{
			"images/I.png",
			"images/J.png",
			"images/L.png",
			"images/O.png",
			"images/S.png",
			"images/T.png",
			"images/Z.png",
		});
		
		canvas = new TetrisCanvas(game);

		JFrame frame = new JFrame("Tetris");
		frame.add(buildUI());
		frame.setResizable(false);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.addKeyListener(game.new InputListener());
		frame.requestFocusInWindow();
	}

	/**
	 * Loads the image for a square.
	 * @param path - the location of the images to load
	 */
	void loadImg(String[] path)
	{
		for(int i = 0; i < path.length; i++)
			try
			{
				imgs[i] = ImageIO.read(new File(path[i]));
			}
			catch (IOException e)
			{
				System.err.println("Cannot read file: " + path);
				System.exit(1);
			}
	}

	void setNextPiece(int id)
	{
		try {
			Class<?> pclass = getPieceFromID(id);
			Constructor<?> pconst = pclass.getDeclaredConstructor(Integer[][].class);
			nextp = (Piece) pconst.newInstance((Object) null);
		} catch (Exception e) {e.printStackTrace();}
	}
	
	private JPanel buildUI()
	{
		sidePanel = new JPanel()
		{
			@Override
			public void paintComponent(Graphics g)
			{
				super.paintComponent(g);
				Graphics2D g2d = (Graphics2D) g;
				
				//grid
				int size = SQUARE_SIZE;
				int o = size/2;
				g2d.drawLine(0, 0, 0, 20 * size);
				g2d.setColor(Color.WHITE);
				for(int r = 0; r < 3; r++)
					g2d.drawLine(o, o + r * size, o + 4 * size, o + r * size);
				for(int c = 0; c < 5; c++)
					g2d.drawLine(o + c * size, o, o + c * size, o + 2 * size);

				//squares
				if(nextp != null)
					for(Point p: nextp.getSquares())
						if(p != null)
							g2d.drawImage(imgs[nextp.id], (int) ((p.x - 2.5) * size),
								(int) ((p.y + 0.5) * size), size, size, null);
			}
		};
		sidePanel.setPreferredSize(new Dimension(SQUARE_SIZE * 5, SQUARE_SIZE * 20));
		
		
		JPanel panel = new JPanel(new BorderLayout());
		panel.add(canvas, BorderLayout.CENTER);
		panel.add(sidePanel, BorderLayout.EAST);
		return panel;
	}
	
	/**
	 * Wrapper method for {@code TetrisCanvas.paintComponent()}.
	 */
	void repaint()
	{
		canvas.repaint();
		sidePanel.repaint();
	}

	/**
	 * Wrapper method for {@code TetrisCanvas.updateShadow()}.
	 * @param p - the updated drop shadow for the current {@code Piece}
	 */
	void updateShadow(Piece p)
	{
		canvas.updateShadow(p);
	}

	/**
	 * A {@code Component} to draw on.
	 * @author Joshua Bicknese
	 */
	private class TetrisCanvas extends JPanel
	{
		ArrayList<Piece> pieces;
		Piece shadow;
		int size = UI.SQUARE_SIZE;

		/**
		 * Constructs the {@code Canvas} to draw on.
		 * @param game - the {@code Game} to draw from
		 */
		TetrisCanvas(Game game)
		{
			pieces = game.getPieces();
			try {
				shadow = new Piece(null, -1, null) {};
			} catch (PieceCollisionException e) {}
			setPreferredSize(new Dimension(size * 10, size * 20));
		}
		
		void updateShadow(Piece p)
		{
			this.shadow = p;
		}

		@Override
		public void paintComponent(Graphics g)
		{
			super.paintComponent(g);
			Graphics2D g2d = (Graphics2D) g;
//			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//			g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
			
			//grid
			g2d.setColor(Color.WHITE);
			for(int r = 0; r < 21; r++)
				g2d.drawLine(0, r * size, 10 * size, r * size);
			for(int c = 0; c < 11; c++)
				g2d.drawLine(c * size, 0, c * size, 20 * size);
			
			//shadow
			g2d.setColor(Color.GRAY);
			for(Point p: shadow.getSquares())
				g2d.drawRoundRect(p.x * size, p.y * size, size - 1, size - 1, 12, 12);
			
			//squares
			for(Piece pc: pieces)
				for(Point p: pc.getSquares())
					if(p != null)
						g2d.drawImage(imgs[pc.id], p.x * size, p.y * size, size, size, null);
		}
	}
}
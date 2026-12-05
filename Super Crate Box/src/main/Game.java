package main;
//TODO document each method

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

import shoot.*;
import character.*;

public class Game extends JPanel
{
	private static final int FRAME_WIDTH = 800, FRAME_HEIGHT = 600;
	private static ArrayList<Platform> environment;
	private static ArrayList<AbstractCharacter> chars = new ArrayList<>();
	//TODO move shots to Weapon,
	private static ArrayList<AbstractShot> shots = new ArrayList<>();
	private Timer frameTimer;
	private Hero hero;
	private int count;
	
	class Listener extends KeyAdapter implements ActionListener
	{
		private boolean leftPressed, rightPressed, jumpPressed, shootPressed;
		
		@Override
		public void keyPressed(KeyEvent e)
		{
			int code = e.getKeyCode();

			if(code == KeyEvent.VK_ESCAPE)
			{
				System.exit(0);
			}
			if(code == KeyEvent.VK_P)
			{
				if(frameTimer.isRunning())
					frameTimer.stop();
				else
					frameTimer.start();
			}
			if(code == KeyEvent.VK_LEFT)
			{
				leftPressed = true;
				hero.setSpeed(-9);
				hero.setFacingLeft(1);
			}
			if(code == KeyEvent.VK_RIGHT)
			{
				rightPressed = true;
				hero.setSpeed(9);
				hero.setFacingLeft(-1);
			}
			if(code == KeyEvent.VK_Z)
			{
				jumpPressed = true;
			}
			if(code == KeyEvent.VK_X)
			{
				if(!shootPressed)
					shots.add(new DiscShot(hero));
				shootPressed = true;
			}
			//for debugging
			if(code == KeyEvent.VK_I)
			{
				printDebugInfo();
			}
		}
		
		@Override
		public void keyReleased(KeyEvent e)
		{
			int code = e.getKeyCode();

			if(code == KeyEvent.VK_LEFT)
			{
				leftPressed = false;
				if(!rightPressed)
					hero.setSpeed(0);
			}
			if(code == KeyEvent.VK_RIGHT)
			{
				rightPressed = false;
				if(!leftPressed)
					hero.setSpeed(0);
			}
			if(code == KeyEvent.VK_Z)
			{
				jumpPressed = false;
			}
			if(code == KeyEvent.VK_X)
			{
				shootPressed = false;
			}
		}

		@Override
		public void actionPerformed(ActionEvent arg0)
		{
			//character movement
			for(AbstractCharacter ac: chars)
			{
				if(canMoveY(ac.getHitBox()))
					ac.getHitBox().setBottom((int) ac.getHitBox().getGrav().timeUpdate(count));
				if(canMoveX(ac))
					ac.getHitBox().setLeft(ac.getHitBox().getLeft() + ac.getSpeed());
				//teleports enemies back to top
				if(!ac.equals(hero) && ac.getHitBox().getTop() > FRAME_HEIGHT)
				{
					ac.getHitBox().setTop(0 - ac.getHitBox().getHeight());
					ac.getHitBox().setCenterX(FRAME_WIDTH / 2 + 20 * ac.isFacingLeft());
					ac.getHitBox().getGrav().end();
				}
			}
			//TODO spawn
			if(count % 15 == 0)
			{
				chars.add(new LittleGuy(FRAME_WIDTH / 2, 0));
			}
			//animations
			for(int i = 0; i < shots.size(); i++)
			{
				shots.get(i).animate(count);
			}
			//animations
			for(int i = 0; i < chars.size(); i++)
			{
				chars.get(i).animate(count);
			}
			
			if(jumpPressed)
				hero.getHitBox().getGrav().startJump(hero.getHitBox().getTop());
			
			count++;
			repaint();
		}
	}

	public Game()
	{
		setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));
		
		try
		{
			environment = Platform.readMap("src/maps/construction site.txt");
		}
		catch(FileNotFoundException e)
		{
			try
			{
				environment = Platform.readMap("Super Crate Box/maps/construction site.txt");
			}
			catch(FileNotFoundException e1)
			{
				e1.printStackTrace();
				Toolkit.getDefaultToolkit().beep();
				System.exit(1);
			}
		}
		hero = new Hero(FRAME_WIDTH / 2, FRAME_HEIGHT / 2);
		chars.add(hero);
		
		Listener l = new Listener();
		addKeyListener(l);
		setFocusable(true);
		frameTimer = new Timer(20, l);
		frameTimer.start();
	}

	@Override
	public void paint(Graphics g)
	{
		super.paintComponent(g);

		g.setColor(new Color(230, 230, 230));
		g.fillRect(0, 0, FRAME_WIDTH, FRAME_HEIGHT);
		
		g.setColor(Color.RED.darker());
		for(int i = 0; i < environment.size(); i++)
		{
			HitBox block = environment.get(i).getHitBox();
			g.fillRect(block.getLeft(), block.getTop(), block.getWidth(), block.getHeight());
		}

		for(AbstractCharacter ac: chars)
		{
			drawCharacter(g, ac);
		}
		
		for(AbstractShot p: shots)
		{
			drawShot(g, p);
		}
	}

	public static void drawCharacter(Graphics g, AbstractCharacter ac)
	{
		BufferedImage img = ac.getImage();
		int left = ac.getHitBox().getLeft();
		int top = ac.getHitBox().getTop();
		int right = ac.getHitBox().getRight();
		int bottom = ac.getHitBox().getBottom();
		int imgWidth = img.getWidth();
		int imgHeight = img.getHeight();
		
		if(ac.isFacingLeft() == -1)
			g.drawImage(img, left, top, right, bottom, imgWidth, 0, 0, imgHeight, null);
		else
			g.drawImage(img, left, top, right, bottom, 0, 0, imgWidth, imgHeight, null);
	}

	public static void drawShot(Graphics g, AbstractShot shot)
	{
		BufferedImage img = shot.getImage();
		int imgWidth = img.getWidth();
		int imgHeight = img.getHeight();
		HitBox hb = shot.getHitBox();
		int left = hb.getLeft();
		int top = hb.getTop();
		int right = hb.getRight();
		int bottom = hb.getBottom();
		g.drawImage(img, left, top, right, bottom, 0, 0, imgWidth, imgHeight, null);
	}

	public boolean canMoveX(AbstractCharacter ac)
	{
		HitBox body = ac.getHitBox();
		int speed = ac.getSpeed();
		int bottom = body.getBottom();
		int left = body.getLeft();
		int right = body.getRight();
		int top = body.getTop();

		if(left + speed < 0)
		{
			body.setLeft(0);
			if(!ac.equals(hero))
			{
				ac.setFacingLeft(-1);
				ac.setSpeed(speed);
			}
			return false;
		}
		if(right + speed > FRAME_WIDTH)
		{
			body.setRight(FRAME_WIDTH);
			if(!ac.equals(hero))
			{
				ac.setFacingLeft(1);
				ac.setSpeed(-speed);
			}
			return false;
		}

		for(int i = 0; i < environment.size(); i++)
		{
			HitBox block = environment.get(i).getHitBox();

			boolean atGoodYForBump = bottom > block.getTop() && top < block.getBottom();
			boolean isLeftBump = left + speed < block.getRight() && left > block.getLeft() && atGoodYForBump;
			boolean isRightBump = right + speed > block.getLeft() && right < block.getRight() && atGoodYForBump;

			if(isLeftBump)
			{
				body.setLeft(block.getRight());
				if(!ac.equals(hero))
				{
					ac.setFacingLeft(-1);
					ac.setSpeed(-speed);
				}
				return false;
			}
			if(isRightBump)
			{
				body.setRight(block.getLeft());
				if(!ac.equals(hero))
				{
					ac.setFacingLeft(1);
					ac.setSpeed(-speed);
				}
				return false;
			}
		}

		return true;
	}

	public static boolean canMoveY(HitBox body)
	{
		double jumpY = body.getGrav().getJumpIncrement();
		double fallY = body.getGrav().getFallIncrement();

		int bottom = body.getBottom();
		int left = body.getLeft();
		int right = body.getRight();
		int top = body.getTop();

		//jump and hit a block
		for(int i = 0; i < environment.size(); i++)
		{
			HitBox block = environment.get(i).getHitBox();

			boolean atCorrectXForBump = right > block.getLeft() && left < block.getRight();
			boolean isTopBump = top - jumpY < block.getBottom() && top > block.getTop() && atCorrectXForBump;

			if(isTopBump && body.getGrav().getStatus() == GravityEvent.JUMPING)
			{
				body.setTop(block.getBottom());
				body.getGrav().end();
				return false;
			}
		}

		//canMoveY would always return false without this
		if(body.getGrav().getStatus() == GravityEvent.JUMPING)
			return true;

		//fall on a platform
		for(int i = 0; i < environment.size(); i++)
		{
			HitBox block = environment.get(i).getHitBox();

			boolean atCorrectXForBump = right > block.getLeft() && left < block.getRight();
			boolean isBottomBump = bottom + fallY >= block.getTop() && bottom < block.getBottom() && atCorrectXForBump;

			if(isBottomBump)
			{
				//the last delta y before landing happened to coincide with the top of the platform
				boolean stillFalling = body.getGrav().getStatus() == GravityEvent.FALLING;
				
				if(block.getTop() != bottom || stillFalling)
				{
					body.setBottom(block.getTop());
					body.getGrav().end();
				}
				return false;
			}
		}

		//start falling
		if(body.getGrav().getStatus() == GravityEvent.NOT_MOVING)
			body.getGrav().startFall(bottom);

		return true;
	}

	public static ArrayList<AbstractCharacter> getChars()
	{
		return chars;
	}

	public static ArrayList<Platform> getMap()
	{
		return environment;
	}

	public static void removeShot(AbstractShot as)
	{
		shots.remove(as);
	}

	public static void removeChar(AbstractCharacter ac)
	{
		chars.remove(ac);
	}
	
	public void printDebugInfo()
	{
		System.out.println("gravity: " + hero.getHitBox().getGrav().getStatus());
	}

	public static void main(String[] args)
	{
		JFrame f = new JFrame();
		f.add(new Game());
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setTitle("Platform Testing");
		f.setResizable(false);
		f.pack();
		f.setLocationRelativeTo(null);
		f.setVisible(true);
	}
}
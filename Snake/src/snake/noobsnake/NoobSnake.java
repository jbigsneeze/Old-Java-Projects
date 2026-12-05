package snake.noobsnake;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

@SuppressWarnings("serial")
public class NoobSnake extends JPanel implements KeyListener, ActionListener
{
	private Timer t, jump;
	private volatile int velX, velY;
	private int appleCol, appleRow, segmentLength, count, delay, skippedKeyCode;
	private ArrayList<Integer> snakeRows = new ArrayList<>();
	private ArrayList<Integer> snakeCols = new ArrayList<>();
	private boolean isKeyPressedThisIteration, isKeyPressInQueue, win;
	public static final int FRAME_WIDTH = 587, FRAME_HEIGHT = 390;

	public NoobSnake()
	{
		segmentLength = 16;
		velX = 1;
		delay = 100;
		jump = new Timer(40, this);
		t = new Timer(delay, this);
		t.start();

		snakeRows.add(10);
		snakeRows.add(10);
		snakeRows.add(10);
		snakeRows.add(10);

		snakeCols.add(14);
		snakeCols.add(15);
		snakeCols.add(16);
		snakeCols.add(17);
	}

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		g.setColor(new Color(230, 230, 230));
		for(int i = 2; i < 580; i += 16)
		{
			g.drawLine(i, 2, i, 354);
			if(i < 370) g.drawLine(2, i, 578, i);
		}

		paintApple(g);
		paintSnake(g);

		if(isDead())
		{
			jump.removeActionListener(this);
			t.stop();
			paintGameOver(g);
		}

		if(win)
		{
			jump.removeActionListener(this);
			t.stop();
			win(g);
		}
	}

	public void paintSnake(Graphics g)
	{
		float snakeHue = 0.35f;
		//starting with the head
		for(int i = 0; i < snakeRows.size(); i++)
		{
			g.setColor(Color.getHSBColor((float) (snakeHue + i*(1.0/500)), 1, 1));
			g.fillRect(3 + segmentLength * snakeCols.get(snakeRows.size() - 1 - i),
					   3 + segmentLength * snakeRows.get(snakeRows.size() - 1 - i),
					   segmentLength - 1, segmentLength - 1);
		}
	}

	public void paintApple(Graphics g)
	{
		int d = 18;
		int x = appleCol * 16;
		int y = appleRow * 16;

		g.setColor(Color.RED);
		g.fillArc(x, y, d, d, 150, 240);

		double centerX = (d / 4) * Math.cos(.5236);
		double centerY = (d / 4) * Math.sin(.5236);
		g.fillOval(x + d / 2 - (int)centerX - d / 4,
			y + d / 2 - (int)centerY - d / 4, d / 2, d / 2);
		g.fillOval(x + d / 2 + (int)centerX - d / 4,
			y + d / 2 - (int)centerY - d / 4, d / 2, d / 2);
		g.setColor(new Color(128, 64, 0));
		g.fillRect(x + d / 2, y + d / 7, 2, d / 10);
		g.setColor(Color.GREEN.darker());
		g.fillArc(x + d / 2, y, d / 3, d / 5, 20, 180);
	}

	public static void paintGameOver(Graphics g)
	{
		g.setColor(Color.RED);
		g.drawString("GAME OVER", 250, 150);
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{		
		int headRow = snakeRows.get(snakeRows.size() - 1);
		int headCol = snakeCols.get(snakeCols.size() - 1);

		snakeRows.add(headRow + velY);
		snakeCols.add(headCol + velX);
		if(count == 0)
		{
			snakeRows.remove(0);
			snakeCols.remove(0);
		}
		else
		{
			count--;
		}
		if(headRow == appleRow && headCol == appleCol)
		{
			tossApple();
			grow();
		}

		if(isKeyPressInQueue)
		{
			rememberKeyPress(skippedKeyCode);
			isKeyPressInQueue = false;
			skippedKeyCode = 0;
		}
		isKeyPressedThisIteration = false;
		repaint();
	}

	@Override
	public void keyPressed(KeyEvent e)
	{
		int code = e.getKeyCode();
		boolean isArrowKey = code == KeyEvent.VK_DOWN || code == KeyEvent.VK_UP || code == KeyEvent.VK_LEFT || code == KeyEvent.VK_RIGHT;
		if(isKeyPressedThisIteration && isArrowKey)
		{
			isKeyPressInQueue = true;
			skippedKeyCode = code;
			return;
		}

		if(code == KeyEvent.VK_DOWN)
		{
			if(velY == -1) return;
			velY = 1;
			velX = 0;
		}
		if(code == KeyEvent.VK_UP)
		{
			if(velY == 1) return;
			velY = -1;
			velX = 0;
		}
		if(code == KeyEvent.VK_LEFT)
		{
			if(velX == 1) return;
			velY = 0;
			velX = -1;
		}
		if(code == KeyEvent.VK_RIGHT)
		{
			if(velX == -1) return;
			velY = 0;
			velX = 1;
		}
		if(code == KeyEvent.VK_ESCAPE) System.exit(0);
		if(code == KeyEvent.VK_P)
		{
			if(t.isRunning()) t.stop();
			else t.start();
		}
		if(code == KeyEvent.VK_SPACE && t.isRunning())
		{
			jump.start();
		}

		isKeyPressedThisIteration = true;
	}

	@Override
	public void keyTyped(KeyEvent e) {}

	@Override
	public void keyReleased(KeyEvent e)
	{
		int code = e.getKeyCode();

		if(code == KeyEvent.VK_SPACE) jump.stop();
	}

	public void rememberKeyPress(int code)
	{
		if(code == KeyEvent.VK_DOWN)
		{
			if(velY == -1) return;
			velY = 1;
			velX = 0;
		}
		if(code == KeyEvent.VK_UP)
		{
			if(velY == 1) return;
			velY = -1;
			velX = 0;
		}
		if(code == KeyEvent.VK_LEFT)
		{
			if(velX == 1) return;
			velY = 0;
			velX = -1;
		}
		if(code == KeyEvent.VK_RIGHT)
		{
			if(velX == -1) return;
			velY = 0;
			velX = 1;
		}
	}

	public boolean isDead()
	{
		if(snakeRows.get(snakeRows.size() - 1) < 0) return true;
		if(snakeRows.get(snakeRows.size() - 1) > 21) return true;
		if(snakeCols.get(snakeCols.size() - 1) < 0) return true;
		if(snakeCols.get(snakeCols.size() - 1) > 35) return true;

		int headRow = snakeRows.get(snakeRows.size() - 1);
		int headCol = snakeCols.get(snakeCols.size() - 1);

		for(int i = 0; i < snakeCols.size() - 1; i++)
		{
			if(headRow == snakeRows.get(i) && headCol == snakeCols.get(i))
			{
				return true;
			}
		}

		return false;
	}

	public void tossApple()
	{
		Random r = new Random();
		appleRow = r.nextInt(22);
		appleCol = r.nextInt(36);

		if(snakeRows.size() == 22*36)
		{
			win = true;
			return;
		}
		
		if(isCellOccupied(appleRow, appleCol))
		{
			tossApple();
		}
	}

	public boolean isCellOccupied(int row, int col)
	{
		for(int i = 0; i < snakeRows.size(); i++)
		{
			if(row == snakeRows.get(i) && col == snakeCols.get(i)) return true;
		}

		return false;
	}

	public void grow()
	{
		count += 4;
	}

	public void win(Graphics g)
	{
		g.drawString("YOU WIN!", FRAME_WIDTH / 2, FRAME_HEIGHT / 2);
	}

	public static void main(String[] args)
	{
		NoobSnake s = new NoobSnake();
		s.tossApple();

		JFrame f = new JFrame();
		f.add(s);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setTitle("SHNURGH :3");
		f.setSize(FRAME_WIDTH, FRAME_HEIGHT);
		f.setResizable(false);
		f.setLocationRelativeTo(null);
		f.setVisible(true);
		f.addKeyListener(s);
		f.setFocusable(true);
		f.setFocusTraversalKeysEnabled(false);
	}
}
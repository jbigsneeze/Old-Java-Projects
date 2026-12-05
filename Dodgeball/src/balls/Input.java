package balls;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.Timer;

public class Input extends KeyAdapter
{
	public final static int UP = KeyEvent.VK_W;
	public final static int DOWN = KeyEvent.VK_S;
	public final static int LEFT = KeyEvent.VK_A;
	public final static int RIGHT = KeyEvent.VK_D;
	
	private boolean left, right, up, down;
	private int vert, hori;
	private Dodgeball bb;
	private Timer timer;
	
	Input(Dodgeball b, Timer t)
	{
		this.bb = b;
		timer = t;
	}
	
	void updateVelocity()
	{
		Ball player = bb.getPlayer();
		double n = Ball.BALL_SPEED * Math.cos(Math.PI / 4);
		double sp = Ball.BALL_SPEED;
		if(hori == 0 && vert == 0) player.setVel(0, 0);
		if(hori == 0 && vert == -1) player.setVel(0, -sp);
		if(hori == -1 && vert == -1) player.setVel(-n, -n);
		if(hori == -1 && vert == 0) player.setVel(-sp, 0);
		if(hori == -1 && vert == 1) player.setVel(-n, n);
		if(hori == 0 && vert == 1) player.setVel(0, sp);
		if(hori == 1 && vert == 1) player.setVel(n, n);
		if(hori == 1 && vert == 0) player.setVel(sp, 0);
		if(hori == 1 && vert == -1) player.setVel(n, -n);
	}

	@Override
	public void keyPressed(KeyEvent e)
	{
		int code = e.getKeyCode();
		if(code == KeyEvent.VK_ESCAPE) System.exit(0);
		if(code == KeyEvent.VK_I) bb.printDebugInfo();
		if(code == KeyEvent.VK_P)
		{
			if(bb.isAlive() && !timer.isRunning())
				timer.start();
			else
				timer.stop();
		}
		if(code == KeyEvent.VK_N)
		{
			bb.reconstruct();
			timer.start();
		}
		if(code == KeyEvent.VK_SPACE)
			bb.shoot();
		if(code == UP)
		{
			up = true;
			if(down) vert = 0;
			else vert = -1;
		}
		if(code == DOWN)
		{
			down = true;
			if(up) vert = 0;
			else vert = 1;
		}
		if(code == LEFT)
		{
			left = true;
			if(right) hori = 0;
			else hori = -1;
		}
		if(code == RIGHT)
		{
			right = true;
			if(left) hori = 0;
			else hori = 1;
		}
		updateVelocity();
	}

	@Override
	public void keyReleased(KeyEvent e)
	{
		int code = e.getKeyCode();
		if(code == UP)
		{
			up = false;
			if(!down) vert = 0;
			else vert = 1;
		}
		if(code == DOWN)
		{
			down = false;
			if(!up) vert = 0;
			else vert = -1;
		}
		if(code == LEFT)
		{
			left = false;
			if(!right) hori = 0;
			else hori = 1;
		}
		if(code == RIGHT)
		{
			right = false;
			if(!left) hori = 0;
			else hori = -1;
		}
		updateVelocity();
	}
}

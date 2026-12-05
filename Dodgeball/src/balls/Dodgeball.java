package balls;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Rectangle2D;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

//TODO powerups
//TODO powerdowns & weapons
//TODO points
//TODO distractions
//TODO images
//TODO main menu
public class Dodgeball extends JPanel
{
	public static final int PANEL_WIDTH = 1200, PANEL_HEIGHT = 800;
	private ArrayList<Ball> balls;
	private ArrayList<Ball> shots;
	private ArrayList<Rectangle> env;
	private Ball pl;
	private Point crosshair = new Point();
	private JLabel numLabel = new JLabel(), motivationLabel = new JLabel();
	private int frames;
	private boolean alive;
	
	private boolean doneSpawning = false;
	
	Dodgeball()
	{
		reconstruct();
	}

	void reconstruct()
	{
		setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
		addMouseMotionListener(new MouseAdapter()
		{
			@Override
			public void mouseMoved(MouseEvent e)
			{
				int x = e.getX();
				int y = e.getY();
				crosshair = new Point(x, y);
			}
		});
		pl = new Ball(PANEL_WIDTH / 2, PANEL_HEIGHT - PANEL_HEIGHT / 4);
		numLabel.setText("Balls: 0");
		motivationLabel.setText("");
		motivationLabel.setVisible(false);
		env = new ArrayList<>();
		balls = new ArrayList<>();
		shots = new ArrayList<>();
		frames = 0;
		alive = true;
	}

	void timeStep()
	{
		move(pl);
//		for(int i = 0; i < shots.size(); i++)
//			move(shots.get(i));
		for(int i = 0; i < balls.size(); i++)
		{
			Ball b = balls.get(i);
			move(b);
			if(pl.collides(b))
			{
				motivationLabel.setText(getMotivation());
				motivationLabel.setVisible(true);
				alive = false;
			}
			for(Ball s: shots)
				if(s.collides(b))
					balls.remove(b);
		}
		if((frames++ + 1) % 200 == 0)
			spawnBall();
		repaint();
	}

	private String getMotivation()
	{
		ArrayList<String> texts = new ArrayList<>();
		String path = "resources/text.motiv";
		File file = new File("src/" + path);
		if(!file.exists())
			file = new File("Dodgeball/" + path);
		Scanner reader = null;
		String s = null;
		try
		{
			reader = new Scanner(file);
			while(reader.hasNextLine())
				texts.add(reader.nextLine());
			reader.close();

			s = texts.get(new Random().nextInt(texts.size()));
			if(s.contains("%d"))
			{
				if(s.startsWith("%d"))
					s = String.format(s, balls.size(), balls.size() * 10);
				else
					s = String.format(s, (int) (balls.size()*2.65));
			}
		}
		catch(FileNotFoundException e)
		{
			JFrame f = new JFrame("Error :-(");
			f.setLayout(new FlowLayout(FlowLayout.CENTER));
			JPanel p = new JPanel();
			p.setLayout(new GridLayout(3, 1, 5, 5));
			p.add(new JLabel("Can't find motivation file: \"" + path + "\""));
			p.add(new JLabel("Please move the folder containing this file to:"));
			p.add(new JLabel(new File("").getAbsolutePath()));
			f.add(p);
			f.setResizable(false);
			f.pack();
			f.setLocationRelativeTo(null);
			f.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
			f.setVisible(true);
		}
		return s;
	}

	private void spawnBall()
	{
		if(!doneSpawning)
		{
			double vx = (Math.random() - 0.5) * 1;//Ball.BALL_SPEED;
			double vy = (Math.random() - 0.5) * 1;//Ball.BALL_SPEED;
			Ball b = new Ball(PANEL_WIDTH / 2, PANEL_HEIGHT / 2);
			b.setVel(vx, vy);
			balls.add(b);
			
//			Ball b1 = new Ball(PANEL_WIDTH / 2, PANEL_HEIGHT / 2);
//			b1.setVel(0.25, 0);
//			Ball b2 = new Ball(PANEL_WIDTH / 2 + 120,
//							   PANEL_HEIGHT / 2 - 2*Ball.RADIUS*Math.sin(Math.toRadians(45)));
//			b2.setVel(-0.25, 0);
//			balls.add(b2);
//			balls.add(b1);
//			
//			if(balls.size() >= 2)
//				doneSpawning = true;
			numLabel.setText("Balls: " + balls.size());
		}
	}

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2d.setColor(Color.BLUE);
		for(Rectangle r: env)
			g2d.drawRect(r.x, r.y, r.width, r.height);
		g2d.setColor(Color.RED);
		for(Ball s: shots)
			g2d.fillOval((int) Math.round(s.getX()),
				(int) Math.round(s.getY()), s.getDia(), s.getDia());
		g2d.setColor(Color.BLACK);
		g.drawLine(crosshair.x, crosshair.y, (int) pl.getCenterX(), (int) pl.getCenterY());
		g2d.setColor(Color.YELLOW);
		g2d.fillOval((int) Math.round(pl.getX()), (int) Math.round(pl.getY()),
			pl.getDia(), pl.getDia());

		g2d.setColor(Color.BLACK);
		g2d.drawOval((int) Math.round(pl.getX()), (int) Math.round(pl.getY()),
			pl.getDia(), pl.getDia());
		for(int i = 0; i < balls.size(); i++)
		{
			Ball b = balls.get(i);
			int d = b.getDia();
			g2d.drawOval((int) Math.round(b.getX()), (int) Math.round(b.getY()), d, d);
		}
		g2d.setColor(Color.GRAY);
		g2d.drawRect(0, 0, PANEL_WIDTH - 1, PANEL_HEIGHT - 1);
	}

	//TODO wrap around option
	private void move(Ball ball)
	{
		int r = ball.getRadius();
		double x = ball.getCenterX();
		double y = ball.getCenterY();
		double vx = ball.getVelX();
		double vy = ball.getVelY();

		if(ball != pl)
		{
			if(vx + x - r < 0 || vx + x + r > PANEL_WIDTH)
			{
				ball.setVel(-vx, ball.getVelY());
				if(shots.contains(ball)) shots.remove(ball);
			}
			if(vy + y - r < 0 || vy + y + r > PANEL_HEIGHT)
			{
				ball.setVel(ball.getVelX(), -vy);
				if(shots.contains(ball)) shots.remove(ball);
			}
			
			for(Ball other: balls)
			{
				if(ball == other)
					continue;
				if(ball.collides(other))
				{
					double ox = other.getCenterX();
					double oy = other.getCenterY();
					double ovx = other.getVelX();
					double ovy = other.getVelY();
					
//					System.out.println("ball x velocity: " + ball.getVelX());
					
					double normal = Math.toDegrees(Math.atan2(oy - y, ox - x));
//					System.out.printf("normal: %.2f\n", normal);
					
					double vCartesian = Math.toDegrees(Math.atan2(vy, vx));
//					System.out.println("cart. v angle: " + vCartesian);
					vCartesian += 180;
//					System.out.println("adj. cart. v angle: " + vCartesian);
					double vRelative = vCartesian - normal;
//					System.out.printf("relative: %.2f\n", vRelative);
					double vNew = (vRelative > 0) ? normal - vRelative : normal + vRelative;
//					System.out.printf("vNew: %.2f", vNew);
					double vxNew = ball.getSpeed() * Math.cos(Math.toRadians(vNew));
					double vyNew = ball.getSpeed() * Math.sin(Math.toRadians(vNew));

					double ovCartesian = Math.toDegrees(Math.atan2(ovy, ovx));
					ovCartesian += 180;
					double ovRelative = ovCartesian - normal;
					double ovNew = (ovRelative > 0) ? normal - ovRelative : normal + ovRelative;
					double ovxNew = other.getSpeed() * Math.cos(Math.toRadians(ovNew));
					double ovyNew = other.getSpeed() * Math.sin(Math.toRadians(ovNew));
					
					ball.setVel(vxNew, vyNew);
					other.setVel(ovxNew, ovyNew);
					System.out.println();
				}
			}
		}
		else
		{
			if(vx + x - r < 0 || vx + x + r > PANEL_WIDTH)
			{
				ball.setVel(0, ball.getVelY());
				if(x < PANEL_WIDTH / 2) ball.setCenterX(ball.getRadius() + 1);
				else ball.setCenterX(PANEL_WIDTH - ball.getRadius());
				return;
			}
			if(vy + y - r < 0 || vy + y + r > PANEL_HEIGHT)
			{
				ball.setVel(ball.getVelX(), 0);
				if(y < PANEL_HEIGHT / 2) ball.setCenterY(ball.getRadius() + 1);
				else ball.setCenterY(PANEL_HEIGHT - ball.getRadius());
				return;
			}
			for(Rectangle2D rec: env)
			{
				int code = ball.collides(rec);
				if(code == 1 || code == 4)
				{
					double dir = Math.signum(vx);
					x = rec.getCenterX() - dir * (r + rec.getWidth() / 2);
					pl.setVel(0, pl.getVelY());
				}
				else if(code == 2 || code == 8)
				{
					double dir = Math.signum(vy);
					y = rec.getCenterY() - dir * (r + rec.getHeight() / 2);
					pl.setVel(pl.getVelX(), 0);
				}
				else if(code != 0)
				{
					pl.setVel(0, 0);
				}
			}
		}
		ball.setCenter(x + ball.getVelX(), y + ball.getVelY());
	}

	Ball getPlayer()
	{
		return pl;
	}

	JLabel getNumLabel()
	{
		return numLabel;
	}

	public JLabel getMotivationLabel()
	{
		return motivationLabel;
	}

	void shoot()
	{
		double dx = crosshair.x - pl.getCenterX();
		double dy = crosshair.y - pl.getCenterY();
		double ds = Math.hypot(dx, dy);
		double speed = 240;
		Ball b = new Ball(pl.getCenterX(), pl.getCenterY(), 3);
		b.setVel((dx / ds) * speed, (dy / ds) * speed);
		shots.add(b);
	}

	public boolean isAlive()
	{
		return alive;
	}

	public void printDebugInfo()
	{
		//		System.out.println("ball center: " + pl.getCenter());
		//		System.out.println("collision circle center: " + pl.getCollisionPoint());
		//		System.out.println("x velocity: " + pl.getVelX());
		//		System.out.println("y velocity: " + pl.getVelY());
		//		pl.setCenterX(540);

		System.out.println(alive);
	}
}
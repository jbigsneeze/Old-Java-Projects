package balls;

import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class Ball
{
	public static final int RADIUS = 20;
	public static final int BALL_SPEED = 1;
	private double speed;
	private double velX, velY, x, y;
	private int radius;
	private Point2D.Double col = new Point2D.Double();

	public Ball(double x, double y)
	{
		setCenter(x, y);
		this.radius = RADIUS;
	}

	//TODO remove
	public Ball(double x, double y, int radius)
	{
		setCenter(x, y);
		this.radius = radius;
	}
	
	//TODO allow for fast moving Balls
	public boolean collides(Ball b)
	{
		boolean alreadyHit = !intersects(new Ball(x + velX, y + velY), b);
		if(intersects(this, b) && !alreadyHit)
			return true;
		return false;
	}
	
	private static boolean intersects(Ball b1, Ball b2)
	{
		Point2D.Double c1 = b1.getCenter();
		Point2D.Double c2 = b2.getCenter();
		double lx = c1.x - c2.x;
		double ly = c1.y - c2.y;
		
		double aabb = lx*lx + ly*ly;
		double cc = Math.pow(b1.radius + b2.radius, 2);
		return aabb < cc;
	}

	public int collides(Rectangle2D r)
	{
		Ellipse2D.Double collCircle = new Ellipse2D.Double(
			col.x - radius, col.y - radius, radius*2, radius*2);
		if(collCircle.intersects(r)) return r.outcode(col.x, col.y);
		return 0;
	}

	private void updateCollisionPoint()
	{
		Point2D.Double c = getCenter();
		col.setLocation(c.x + velX, c.y + velY);
	}

	public Point2D.Double getCollisionPoint()
	{
		return col;
	}

	public int getRadius()
	{
		return radius;
	}

	public int getDia()
	{
		return 2 * radius;
	}

	public double getSpeed()
	{
		return speed;
	}
	
	public double getVelX()
	{
		return velX;
	}

	public double getVelY()
	{
		return velY;
	}

//	public void setVelX(double vx)
//	{
//		velX = vx;
//		updateCollisionPoint();
//	}
//
//	public void setVelY(double vy)
//	{
//		velY = vy;
//		updateCollisionPoint();
//	}

	public void setVel(double vx, double vy)
	{
		velX = vx;
		velY = vy;
		speed = Math.sqrt(velX * velX + velY * velY);
		updateCollisionPoint();
	}

	public Point2D.Double getCenter()
	{
		return new Point2D.Double(x + radius,y + radius);
	}

	public void setCenter(double x, double y)
	{
		setCenterX(x);
		setCenterY(y);
	}

	public double getCenterX()
	{
		return x + radius;
	}

	public double getCenterY()
	{
		return y + radius;
	}

	public Point2D.Double getLocation()
	{
		return new Point2D.Double(x, y);
	}

	public double getX()
	{
		return x;
	}

	public double getY()
	{
		return y;
	}

	public void setCenterX(double x)
	{
		this.x = x - radius;
		updateCollisionPoint();
	}

	public void setCenterY(double y)
	{
		this.y = y - radius;
		updateCollisionPoint();
	}
}
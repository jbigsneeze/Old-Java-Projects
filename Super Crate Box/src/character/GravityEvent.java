package character;

public class GravityEvent
{
	private int time, status, prevStatus;
	private double y, yPrev, yInit;

	public static final double ACCEL_OF_GRAVITY = 1.2;
	public static final int INIT_VELOCITY = 23;
	public static final int NOT_MOVING = 0;
	public static final int FALLING = 1;
	public static final int JUMPING = 2;

	public int getStatus()
	{
		return status;
	}
	
	public int getPrevStatus()
	{
		return prevStatus;
	}
	
	private void setStatus(int status)
	{
		prevStatus = status;
		this.status = status;
	}

	public void startFall(double initY)
	{
		setStatus(FALLING);
		time = 0;
		this.yInit = initY;
		y = initY;
	}

	public void startJump(double initY)
	{
		boolean onAPlatform = status == NOT_MOVING;
		boolean atApex = prevStatus == JUMPING;
		if(atApex || !onAPlatform) return;
		
		setStatus(JUMPING);
		time = 0;
		this.yInit = initY;
		y = initY;
		yPrev = Double.MAX_VALUE;
	}

	public double getFallIncrement()
	{
		return Math.abs(yInit + ACCEL_OF_GRAVITY * time * time - y);
	}
	
	public double getJumpIncrement()
	{
		return Math.abs(yInit - INIT_VELOCITY * time + ACCEL_OF_GRAVITY * time * time - y);
	}

	/**
	 * @param frameCount the frame in which this update occurs 
	 */
	public double timeUpdate(int frameCount)
	{
		if(status == FALLING)
		{
			y = yInit + ACCEL_OF_GRAVITY * time * time;
			time++;
		}

		if(status == JUMPING)
		{
			y = yInit - INIT_VELOCITY * time + ACCEL_OF_GRAVITY * time * time;
			if(y > yPrev)
				end();
			time++;
			yPrev = y;
		}

		return y;
	}

	public void end()
	{
		setStatus(NOT_MOVING);
		time = 0;
		yInit = y;
	}
}
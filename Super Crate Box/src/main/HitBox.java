package main;

import character.GravityEvent;

public class HitBox
{
	private int left, top, width, height;
	private boolean isMovable;
	private GravityEvent grav;
	
	public HitBox(int left, int top, int width, int height, boolean isMovable)
	{
		this.left = left;
		this.top = top;
		this.width = width;
		this.height = height;
		this.isMovable = isMovable;
		
		if(isMovable)
			grav = new GravityEvent();
	}
	
	public GravityEvent getGrav()
	{
		return grav;
	}
	
	public int getBottom()
	{
		return top + height;
	}
	
	public int getLeft()
	{
		return left;
	}
	
	public int getRight()
	{
		return left + width;
	}
	
	public int getTop()
	{
		return top;
	}
	
	public int getWidth()
	{
		return width;
	}
	
	public int getHeight()
	{
		return height;
	}
	
	public void setBottom(int givenBottom)
	{
		if(isMovable)
			top = givenBottom - height;
	}
	
	public void setLeft(int givenLeft)
	{
		if(isMovable)
			left = givenLeft;
	}
	
	public void setRight(int givenRight)
	{
		if(isMovable)
			left = givenRight - width;
	}
	
	public void setTop(int givenTop)
	{
		if(isMovable)
			top = givenTop;
	}
	
	public void setCenterX(int x)
	{
		left = x - (width / 2);
	}
}

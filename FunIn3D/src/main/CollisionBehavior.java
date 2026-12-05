package main;

import java.util.Enumeration;

import javax.media.j3d.Behavior;
import javax.media.j3d.BoundingBox;
import javax.media.j3d.Bounds;
import javax.media.j3d.Node;
import javax.media.j3d.WakeupCondition;
import javax.media.j3d.WakeupCriterion;
import javax.media.j3d.WakeupOnCollisionEntry;
import javax.media.j3d.WakeupOnCollisionExit;
import javax.media.j3d.WakeupOnCollisionMovement;
import javax.media.j3d.WakeupOr;
import javax.vecmath.Point3d;
import javax.vecmath.Vector3d;

public class CollisionBehavior extends Behavior
{
	private WakeupCondition wc;
	private Vector3d collision;

	public CollisionBehavior(Node obj)
	{
		wc = new WakeupOr(new WakeupCriterion[]{
			new WakeupOnCollisionEntry(obj),
			new WakeupOnCollisionMovement(obj),
			new WakeupOnCollisionExit(obj)});
	}

	@Override
	public void initialize()
	{
		wakeupOn(wc);
	}

	@Override
	public void processStimulus(Enumeration criteria)
	{
		WakeupCriterion wc = (WakeupCriterion) criteria.nextElement();
		if(wc instanceof WakeupOnCollisionEntry)
		{
			Bounds b = ((WakeupOnCollisionEntry) wc).getTriggeringBounds();
			System.out.println(b);
			Point3d p1 = new Point3d(), p2 = new Point3d();
			((BoundingBox) b).getLower(p1);
			((BoundingBox) b).getUpper(p2);
			if(p1.x == p2.x) collision = new Vector3d(1, 0, 0);
			else if(p1.y == p2.y) collision = new Vector3d(0, 1, 0);
			else if(p1.z == p2.z) collision = new Vector3d(0, 0, 1);
			else collision = new Vector3d(-1, -1, -1);
		}
		else if(wc instanceof WakeupOnCollisionMovement)
		{
//			System.out.println("collision movement");
		}
		else if(wc instanceof WakeupOnCollisionExit)
		{
			System.out.println("exit\n");
			collision = null;
		}
		else System.out.println("unexpected behavior wakeup: " + wc);

		wakeupOn(this.wc);
	}
	
	protected Vector3d getCollisionVector()
	{
		return collision;
	}
}
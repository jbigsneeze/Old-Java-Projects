package main;

import java.awt.AWTEvent;
import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Robot;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.Enumeration;

import javax.media.j3d.BoundingSphere;
import javax.media.j3d.Bounds;
import javax.media.j3d.BranchGroup;
import javax.media.j3d.Transform3D;
import javax.media.j3d.TransformGroup;
import javax.media.j3d.WakeupCriterion;
import javax.media.j3d.WakeupOnAWTEvent;
import javax.media.j3d.WakeupOr;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.vecmath.Matrix3d;
import javax.vecmath.Point3d;
import javax.vecmath.Vector3d;

import com.sun.j3d.utils.behaviors.keyboard.KeyNavigatorBehavior;
import com.sun.j3d.utils.behaviors.mouse.MouseBehavior;
import com.sun.j3d.utils.universe.ViewingPlatform;

public class InputBehaviors
{
	public static final double MOVEMENT_SPEED = 0.3;
	private static double mouseSensitivity = 0.004;

	public static double getMouseSensitivity()
	{
		return mouseSensitivity;
	}

	public static void setMouseSensitivity(double mouseSensitivity)
	{
		InputBehaviors.mouseSensitivity = mouseSensitivity;
	}

	public static MouseBehavior getMouseBehavior(final TransformGroup group, final JPanel panel)
	{
		return new MouseBehavior(MouseBehavior.INVERT_INPUT)
		{
			double xAxisAngle = 0, yAxisAngle = 0;
			int cx, cy;
			Robot robot;
			WakeupOr w;

			@Override
			public void initialize()
			{
				w = new WakeupOr(new WakeupCriterion[] {
					new WakeupOnAWTEvent(AWTEvent.MOUSE_MOTION_EVENT_MASK),
					new WakeupOnAWTEvent(AWTEvent.MOUSE_EVENT_MASK)});
				wakeupOn(w);
				try
				{
					robot = new Robot();
				}
				catch (AWTException e)
				{
					e.printStackTrace();
				}
				updateCrosshair();
			}

			void updateCrosshair()
			{
				Dimension dim = panel.getSize();
				Point p = panel.getLocationOnScreen();
				//screen coordinates
				cx = p.x + dim.width / 2;
				cy = p.y + dim.height / 2;
				robot.mouseMove(cx, cy);
				//back to JPanel coordinates
				cx -= p.x;
				cy -= p.y;
			}

			@Override
			public void processStimulus(Enumeration criteria)
			{
				while(criteria.hasMoreElements())
				{
					WakeupOnAWTEvent woae = (WakeupOnAWTEvent) criteria.nextElement();
					AWTEvent[] events = woae.getAWTEvent();
					MouseEvent[] mEvents = new MouseEvent[events.length];
					for(int i = 0; i < events.length; i++)
					{
						mEvents[i] = (MouseEvent) events[i];
						if(mEvents[i].getID() == MouseEvent.MOUSE_MOVED)
							mouseMoved(mEvents[i]);
						if(mEvents[i].getID() == MouseEvent.MOUSE_PRESSED)
							mousePressed(mEvents[i]);
						if(mEvents[i].getID() == MouseEvent.MOUSE_RELEASED)
							mouseReleased(mEvents[i]);
						if(mEvents[i].getID() == MouseEvent.MOUSE_DRAGGED)
							mouseDragged(mEvents[i]);
					}
				}

				wakeupOn(w);
			}

			void rotateViewMatrix(int dx, int dy)
			{
				yAxisAngle += dx*mouseSensitivity;
				boolean okDown = xAxisAngle + dy*mouseSensitivity > -1.6;
				boolean okUp = xAxisAngle + dy*mouseSensitivity < 1.6;
				if(okDown && okUp)
					xAxisAngle += dy*mouseSensitivity;

				Transform3D t3d = new Transform3D();
				group.getTransform(t3d);

				Vector3d trans = new Vector3d();
				t3d.get(trans);

				Vector3d euler = new Vector3d(xAxisAngle, yAxisAngle, 0);
				t3d.setEuler(euler);
				t3d.setTranslation(trans);

				group.setTransform(t3d);
			}

			@Override
			public void mouseMoved(MouseEvent e)
			{
				int x = e.getX(), y = e.getY();
				int dx = cx - x, dy = cy - y;
				rotateViewMatrix(dx, dy);
				updateCrosshair();
			}

			@Override
			public void mouseDragged(MouseEvent e)
			{
				mouseMoved(e);
			}

			@Override
			public void mousePressed(MouseEvent e)
			{
				System.out.println("pressed");
			}

			@Override
			public void mouseReleased(MouseEvent e)
			{
				System.out.println("released");
			}
		};
	}

	public static KeyNavigatorBehavior getKeyBehavior(final ViewingPlatform vp)
	{
		final TransformGroup group = vp.getViewPlatformTransform();

		return new KeyNavigatorBehavior(group)
		{
			double y;
			boolean w, a, s, d, sh, sp;
			int dz = 0, dx = 0;
			WakeupOnAWTEvent woae;
			CollisionBehavior cb = new CollisionBehavior(vp);
			Timer movement = new Timer(10, new ActionListener()
			{
				@Override
				public void actionPerformed(ActionEvent e)
				{
					Transform3D t3d = new Transform3D();
					group.getTransform(t3d);
					Vector3d v = new Vector3d();
					t3d.get(v);
					v.add(getDirectionVector());
					t3d.setTranslation(v);
					group.setTransform(t3d);

					Bounds b = new BoundingSphere(new Point3d(v.x, v.y, v.z), 1);
					vp.setCollisionBounds(b);
				}
			});

			@Override		
			public void initialize()
			{
				woae = new WakeupOnAWTEvent(AWTEvent.KEY_EVENT_MASK);
				wakeupOn(woae);
				BranchGroup bg = new BranchGroup();
				bg.addChild(cb);
				cb.setSchedulingBounds(new BoundingSphere(new Point3d(), 100));
				Enumeration e = ((ViewingPlatform) group.getParent()).getLocale()
					.getAllBranchGraphs();
				e.nextElement();
				BranchGroup scene = (BranchGroup) e.nextElement();
				scene.addChild(bg);
			}

			@Override
			public void processStimulus(Enumeration criteria)
			{
				WakeupOnAWTEvent woae = (WakeupOnAWTEvent) criteria.nextElement();
				KeyEvent ke = (KeyEvent) woae.getAWTEvent()[0];
				if(ke.getID() == KeyEvent.KEY_PRESSED) keyPressed(ke);
				if(ke.getID() == KeyEvent.KEY_RELEASED) keyReleased(ke);
				wakeupOn(this.woae);
			}

			Vector3d getDirectionVector()
			{
				if(dz == 0 && dx == 0) return new Vector3d(0, y, 0);
				Transform3D t3d = new Transform3D();
				group.getTransform(t3d);
				Matrix3d m = new Matrix3d();
				t3d.getRotationScale(m);
				double x = m.m20;
				double z = -m.m00;
				double delta = 0;
				if(dz > 0 && dx == 0) delta = Math.toRadians(0);
				if(dz > 0 && dx < 0) delta = Math.toRadians(45);
				if(dz == 0 && dx < 0) delta = Math.toRadians(90);
				if(dz < 0 && dx < 0) delta = Math.toRadians(135);
				if(dz < 0 && dx == 0) delta = Math.toRadians(180);
				if(dz < 0 && dx > 0) delta = Math.toRadians(225);
				if(dz == 0 && dx > 0) delta = Math.toRadians(270);
				if(dz > 0 && dx > 0) delta = Math.toRadians(315);
				double theta = Math.atan2(z, x);
				x = (MOVEMENT_SPEED * Math.cos(theta + delta));
				z = (MOVEMENT_SPEED * Math.sin(theta + delta));
				
//				Vector3d coll = cb.getCollisionVector();
//				if(coll != null)
//				{
//					System.out.println("ouch");
//					if(coll.x == 1) x = MOVEMENT_SPEED;
//					if(coll.y == 1) y = MOVEMENT_SPEED;
//					if(coll.z == 1) z = MOVEMENT_SPEED;
//				}
				return new Vector3d(x, y, z);
			}

			@Override
			public void keyPressed(KeyEvent ke)
			{
				int code = ke.getKeyCode();
				if(code == KeyEvent.VK_ESCAPE) System.exit(0);
				if(code == KeyEvent.VK_W)
				{
					w = true;
					if(s) dz = 0;
					else dz = 1;
					if(!movement.isRunning()) movement.start();
				}
				if(code == KeyEvent.VK_S)
				{
					s = true;
					if(w) dz = 0;
					else dz = -1;
					if(!movement.isRunning()) movement.start();
				}
				if(code == KeyEvent.VK_A)
				{
					a = true;
					if(d) dx = 0;
					else dx = 1;
					if(!movement.isRunning()) movement.start();
				}
				if(code == KeyEvent.VK_D)
				{
					d = true;
					if(a) dx = 0;
					else dx = -1;
					if(!movement.isRunning()) movement.start();
				}
				if(code == KeyEvent.VK_SPACE)
				{
					sp = true;
					if(sh) y = 0;
					else y = MOVEMENT_SPEED;
					if(!movement.isRunning()) movement.start();
				}
				if(code == KeyEvent.VK_SHIFT)
				{
					sh = true;
					if(sp) y = 0;
					else y = -MOVEMENT_SPEED;
					if(!movement.isRunning()) movement.start();
				}
				if(code == KeyEvent.VK_I) printDebugInfo();
			}

			@Override
			public void keyReleased(KeyEvent ke)
			{
				int code = ke.getKeyCode();
				if(code == KeyEvent.VK_W)
				{
					w = false;
					if(!s) dz = 0;
					else dz = -1;
				}
				if(code == KeyEvent.VK_S)
				{
					s = false;
					if(!w) dz = 0;
					else dz = 1;
				}
				if(code == KeyEvent.VK_A)
				{
					a = false;
					if(!d) dx = 0;
					else dx = -1;
				}
				if(code == KeyEvent.VK_D)
				{
					d = false;
					if(!a) dx = 0;
					else dx = 1;
				}
				if(code == KeyEvent.VK_SPACE)
				{
					sp = false;
					if(!sh) y = 0;
					else y = -MOVEMENT_SPEED;
				}
				if(code == KeyEvent.VK_SHIFT)
				{
					sh = false;
					if(!sp) y = 0;
					else y = MOVEMENT_SPEED;
				}
				if(w == false && a == false && s == false && d == false
					&& sh == false && sp == false) movement.stop();
			}

			void printDebugInfo()
			{
				Transform3D t3d = new Transform3D();
				group.getTransform(t3d);
				Matrix3d m = new Matrix3d();
				t3d.get(m);
				double a1 = m.m00, a2 = m.m02;
				String dir = "idk";
				if(a1 >= .7) dir = "-Z";
				if(a1 <= -.7) dir = "+Z";
				if(a2 <= -.7) dir = "+X";
				if(a2 >= .7) dir = "-X";
				System.out.println("Facing: " + dir);
				
				Vector3d v = new Vector3d();
				t3d.get(v);
				System.out.printf("At: %.1f, %.1f, %.1f\n", v.x, v.y, v.z);
				
				System.out.println();
			}
		};
	}
}
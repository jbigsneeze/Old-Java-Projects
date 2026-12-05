package main;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Point;
import java.io.File;

import javax.imageio.ImageIO;
import javax.media.j3d.BoundingSphere;
import javax.media.j3d.BranchGroup;
import javax.media.j3d.Canvas3D;
import javax.media.j3d.Group;
import javax.media.j3d.Node;
import javax.media.j3d.View;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import javax.vecmath.Point3d;

import com.sun.j3d.utils.behaviors.keyboard.KeyNavigatorBehavior;
import com.sun.j3d.utils.behaviors.mouse.MouseBehavior;
import com.sun.j3d.utils.universe.SimpleUniverse;
import com.sun.j3d.utils.universe.Viewer;
import com.sun.j3d.utils.universe.ViewingPlatform;

public class Game extends JPanel
{
	private static final long serialVersionUID = 1L;
	public static final int PANEL_HEIGHT = 600;
	public static final int PANEL_WIDTH = 800;
	private SimpleUniverse universe;
	private BranchGroup scene = new BranchGroup();
	Canvas3D canvas = new Canvas3D(SimpleUniverse.getPreferredConfiguration());

	public Game()
	{
		ViewingPlatform vp = new ViewingPlatform();
		vp.setCapability(Group.ALLOW_COLLISION_BOUNDS_WRITE);
		vp.setCapability(Node.ENABLE_COLLISION_REPORTING);
		universe = new SimpleUniverse(vp, new Viewer(canvas));
		View view = canvas.getView();
		view.setBackClipDistance(80);
		view.setFrontClipDistance(0.01);
		view.setFieldOfView(Math.PI / 2);

		scene = Scene.createScene();
		scene.setCapability(Group.ALLOW_CHILDREN_EXTEND);
		scene.compile();
		universe.getLocale().addBranchGraph(scene);

		setLayout(new BorderLayout());
		add(canvas, BorderLayout.CENTER);
		setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
	}

	private static void createViewingPlatformBehaviors(ViewingPlatform vp, JPanel panel)
	{	
		MouseBehavior mouse = InputBehaviors.getMouseBehavior(vp.getViewPlatformTransform(), panel);
		mouse.setSchedulingBounds(new BoundingSphere(new Point3d(0, 0, 0), 100));

		KeyNavigatorBehavior keys = InputBehaviors.getKeyBehavior(vp);
		keys.setSchedulingBounds(new BoundingSphere(new Point3d(0, 0, 0), 100));

		BranchGroup viewGroup = new BranchGroup();
		viewGroup.addChild(mouse);
		viewGroup.addChild(keys);
		vp.getViewPlatformTransform().addChild(viewGroup);
	}
	
//	@Override
//	public void paintComponent(Graphics notUsed)
//	{
//		super.paintComponent(notUsed);
//		Graphics2D g2d = canvas.getGraphics2D();
//		//crosshair
//		int l = 10;
//		int cx = PANEL_WIDTH / 2;
//		int cy = PANEL_HEIGHT / 2;
//		g2d.setColor(Color.GREEN);
//		g2d.drawLine(cx - l, cy, cx + l, cy);
//		g2d.drawLine(cx, cy - l, cx, cy + l);
//	}

	public static void main(String[] args)
	{
		JFrame frame = new JFrame();
		final Game game = new Game();
		frame.add(game);
		frame.setTitle("3D");
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		Cursor c;
		try
		{
			c = frame.getToolkit().createCustomCursor(
				ImageIO.read(new File("images/cursor.png")), new Point(), "");
		}
		catch(Exception e1)
		{
			c = new Cursor(Cursor.CROSSHAIR_CURSOR);
		}
		frame.setCursor(c);

		frame.pack();
//		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		createViewingPlatformBehaviors(game.universe.getViewingPlatform(), game);
	}
}
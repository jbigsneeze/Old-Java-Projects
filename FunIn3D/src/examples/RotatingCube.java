package examples;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.media.j3d.Alpha;
import javax.media.j3d.BoundingSphere;
import javax.media.j3d.BranchGroup;
import javax.media.j3d.Canvas3D;
import javax.media.j3d.RotationInterpolator;
import javax.media.j3d.Transform3D;
import javax.media.j3d.TransformGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import javax.vecmath.Point3d;

import com.sun.j3d.utils.geometry.ColorCube;
import com.sun.j3d.utils.universe.SimpleUniverse;

public class RotatingCube extends JPanel
{
	private static final long serialVersionUID = 1L;

	public RotatingCube()
	{
		// set layout of container, construct canvas3d, add canvas3d
		setPreferredSize(new Dimension(400, 400));
		setLayout(new BorderLayout());
		Canvas3D canvas3d = new Canvas3D(SimpleUniverse.getPreferredConfiguration());
		add(canvas3d, BorderLayout.CENTER);

		// Create the scene; attach it to the virtual universe
		BranchGroup scene = createSceneGraph();
		SimpleUniverse u = new SimpleUniverse(canvas3d);
		u.addBranchGraph(scene);
		u.getViewingPlatform().setNominalViewingTransform();
	}

	public static BranchGroup createSceneGraph()
	{
		// Create the root of the branch graph
		BranchGroup scene = new BranchGroup();

		// Create the TransformGroup node and initialize it to the
		// identity. Enable the TRANSFORM_WRITE capability so that
		// our behavior code can modify it at run time. Add it to
		// the root of the subgraph.
		TransformGroup objTrans = new TransformGroup();
		objTrans.setCapability(TransformGroup.ALLOW_TRANSFORM_WRITE);
		scene.addChild(objTrans);

		// Create a simple Shape3D node; add it to the scene graph.
		objTrans.addChild(new ColorCube(0.4));

		// Create a new Behavior object that will perform the
		// desired operation on the specified transform and add
		// it into the scene graph.
		Transform3D yAxis = new Transform3D();
		Alpha rotationAlpha = new Alpha(-1, 4000);
		RotationInterpolator rotator = new RotationInterpolator(
			rotationAlpha, objTrans, yAxis,
			0.0f, (float) Math.PI*2.0f);
		rotator.setSchedulingBounds(new BoundingSphere(new Point3d(0.0,0.0,0.0), 100.0));
		scene.addChild(rotator);

		// Have Java 3D perform optimizations on this scene graph.
		scene.compile();

		return scene;
	}

	public static void main(String[] args)
	{
		JFrame f = new JFrame("3D");
		f.add(new RotatingCube());
		f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		f.pack();
		f.setLocationRelativeTo(null);
		f.setVisible(true);
	}
}
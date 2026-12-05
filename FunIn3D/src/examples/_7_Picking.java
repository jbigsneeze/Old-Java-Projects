package examples;

import com.sun.j3d.utils.picking.*;
import com.sun.j3d.utils.universe.SimpleUniverse;
import com.sun.j3d.utils.universe.ViewingPlatform;
import com.sun.j3d.utils.behaviors.vp.OrbitBehavior;
import com.sun.j3d.utils.geometry.*;

import javax.media.j3d.*;
import javax.vecmath.*;

import java.awt.event.*;
import java.awt.*;


public class _7_Picking extends MouseAdapter {
	private PickCanvas pickCanvas;

	public _7_Picking()
	{
		Canvas3D canvas = new Canvas3D(SimpleUniverse.getPreferredConfiguration());
		canvas.setSize(400, 400);
		SimpleUniverse universe = new SimpleUniverse(canvas);
		BranchGroup group = new BranchGroup();

		// create a color cube
		Vector3f vector = new Vector3f(-0.3f, 0.0f, 0.0f);
		Transform3D transform = new Transform3D();
		transform.setTranslation(vector);
		TransformGroup transformGroup = new TransformGroup(transform);

		ColorCube cube = new ColorCube(0.3);
		transformGroup.addChild(cube);
		group.addChild(transformGroup);

		//create a sphere
		Vector3f vector2 = new Vector3f(+0.3f, 0.0f, 0.0f);
		Transform3D transform2 = new Transform3D();
		transform2.setTranslation(vector2);
		TransformGroup transformGroup2 = new TransformGroup(transform2);

		Appearance appearance = new Appearance();
		appearance.setPolygonAttributes(
			new PolygonAttributes(PolygonAttributes.POLYGON_LINE,
				PolygonAttributes.CULL_BACK,0.0f));
		Sphere sphere = new Sphere(0.3f,appearance);
		transformGroup2.addChild(sphere);
		group.addChild(transformGroup2);

		ViewingPlatform vp = universe.getViewingPlatform();
		vp.setNominalViewingTransform();
		OrbitBehavior ob = new OrbitBehavior(canvas);
		ob.setSchedulingBounds(new BoundingSphere());
		vp.setViewPlatformBehavior(ob);
		universe.addBranchGraph(group);

		pickCanvas = new PickCanvas(canvas, group);
		pickCanvas.setMode(PickTool.BOUNDS);

		canvas.addMouseListener(this);
		
		Frame frame = new Frame("Box and Sphere");
		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent winEvent) {
				System.exit(0);
			}
		});
		frame.add(canvas);
		frame.pack();
		frame.setVisible(true);
	}

	@SuppressWarnings("unused")
	public static void main( String[] args ) {
		new _7_Picking();
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		pickCanvas.setShapeLocation(e);
		PickResult result = pickCanvas.pickClosest();

		if(result == null) {
			System.out.println("Nothing picked");
		}
		else {
			Primitive p = (Primitive)result.getNode(PickResult.PRIMITIVE);
			Shape3D s = (Shape3D)result.getNode(PickResult.SHAPE3D);

			if (p != null) {
				System.out.println(p.getClass().getName());
			} else if (s != null) {
				System.out.println(s.getClass().getName());
			} else{
				System.out.println("null");
			}
		}
	}
}
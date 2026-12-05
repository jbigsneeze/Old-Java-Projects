package testing;

import javax.media.j3d.BoundingSphere;
import javax.media.j3d.BranchGroup;
import javax.media.j3d.Canvas3D;
import javax.vecmath.Point3d;

import com.sun.j3d.utils.behaviors.vp.OrbitBehavior;
import com.sun.j3d.utils.universe.SimpleUniverse;
import com.sun.j3d.utils.universe.ViewingPlatform;

public class Template
{
	public Template()
	{
		Canvas3D canvas = new Canvas3D(SimpleUniverse.getPreferredConfiguration());
		SimpleUniverse universe = new SimpleUniverse();
		BranchGroup scene = new BranchGroup();
		universe.addBranchGraph(scene);

		OrbitBehavior ob = new OrbitBehavior(canvas);
		ob.setSchedulingBounds(new BoundingSphere(new Point3d(0.0,0.0,0.0), 100.0));
		ViewingPlatform vp = universe.getViewingPlatform();
		vp.setNominalViewingTransform();
		vp.setViewPlatformBehavior(ob);
	}

	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		new Template();
	}
}
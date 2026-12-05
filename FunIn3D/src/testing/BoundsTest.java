package testing;

import javax.media.j3d.Appearance;
import javax.media.j3d.BoundingSphere;
import javax.media.j3d.Bounds;
import javax.media.j3d.BranchGroup;
import javax.media.j3d.Canvas3D;
import javax.media.j3d.Transform3D;
import javax.media.j3d.TransformGroup;
import javax.vecmath.Point3d;
import javax.vecmath.Vector3d;

import com.sun.j3d.utils.behaviors.vp.OrbitBehavior;
import com.sun.j3d.utils.geometry.Primitive;
import com.sun.j3d.utils.geometry.Sphere;
import com.sun.j3d.utils.universe.SimpleUniverse;
import com.sun.j3d.utils.universe.ViewingPlatform;

public class BoundsTest
{
	private BranchGroup scene;

	public BoundsTest()
	{
		Canvas3D canvas = new Canvas3D(SimpleUniverse.getPreferredConfiguration());
		SimpleUniverse universe = new SimpleUniverse();
		scene = new BranchGroup();
		createScene();
		universe.addBranchGraph(scene);

		OrbitBehavior ob = new OrbitBehavior(canvas);
		ob.setSchedulingBounds(new BoundingSphere(new Point3d(0.0,0.0,0.0), 100.0));
		ViewingPlatform vp = universe.getViewingPlatform();
		vp.setNominalViewingTransform();
		vp.setViewPlatformBehavior(ob);
	}

	private void createScene()
	{
		Point3d cen = new Point3d(0, 0, 0);
		float rad = .3f;
		Sphere sphere = new Sphere(rad, new Appearance());
		sphere.setCollisionBounds(new BoundingSphere(cen, rad));
		
		TransformGroup group = new TransformGroup();
		group.addChild(sphere);
		scene.addChild(group);
		
		move(sphere, new Vector3d(.5, -.3, 0));
		System.out.println(sphere.getCollisionBounds());
	}

	public static void move(Primitive p, Vector3d v)
	{
		Transform3D t3d = new Transform3D();
		((TransformGroup) p.getParent()).getTransform(t3d);
		t3d.setTranslation(v);
		((TransformGroup) p.getParent()).setTransform(t3d);

		Bounds b = p.getCollisionBounds();
		b.transform(t3d);
		p.setCollisionBounds(b);
	}

	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		new BoundsTest();
	}
}
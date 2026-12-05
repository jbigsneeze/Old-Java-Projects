package examples;

import javax.media.j3d.BoundingSphere;
import javax.media.j3d.BranchGroup;
import javax.media.j3d.Canvas3D;
import javax.media.j3d.DirectionalLight;
import javax.media.j3d.Transform3D;
import javax.media.j3d.TransformGroup;
import javax.vecmath.Color3f;
import javax.vecmath.Point3d;
import javax.vecmath.Vector3f;

import com.sun.j3d.utils.behaviors.vp.OrbitBehavior;
import com.sun.j3d.utils.geometry.Cone;
import com.sun.j3d.utils.geometry.Cylinder;
import com.sun.j3d.utils.geometry.Sphere;
import com.sun.j3d.utils.universe.SimpleUniverse;
import com.sun.j3d.utils.universe.ViewingPlatform;

public class _3_Positioning {

	public _3_Positioning() {
		Canvas3D canvas = new Canvas3D(SimpleUniverse.getPreferredConfiguration());
		SimpleUniverse universe = new SimpleUniverse();
		BranchGroup scene = new BranchGroup();

		// X axis made of spheres
		for (float x = -1.0f; x <= 1.0f; x += 0.1f)
		{
			Sphere sphere = new Sphere(0.05f);

			Vector3f vector = new Vector3f(x, 0f, 0f);
			Transform3D transform = new Transform3D();
			transform.setTranslation(vector);

			TransformGroup tg = new TransformGroup();
			tg.setTransform(transform);
			tg.addChild(sphere);
			scene.addChild(tg);
		}

		// Y axis made of cones
		for (float y = -1.0f; y <= 1.0f; y += 0.1f)
		{
			Cone cone = new Cone(0.05f, 0.1f);

			Vector3f vector = new Vector3f(0f, y, 0f);
			Transform3D transform = new Transform3D();
			transform.setTranslation(vector);

			TransformGroup tg = new TransformGroup();
			tg.setTransform(transform);
			tg.addChild(cone);
			scene.addChild(tg);
		}

		// Z axis made of cylinders
		for (float z = -1.0f; z <= 1.0f; z += 0.1f)
		{
			Cylinder cylinder = new Cylinder(0.05f, 0.1f);

			Vector3f vector = new Vector3f(0f, 0f, z);
			Transform3D transform = new Transform3D();
			transform.setTranslation(vector);

			TransformGroup tg = new TransformGroup();
			tg.setTransform(transform);
			tg.addChild(cylinder);
			scene.addChild(tg);
		}

		Color3f light1Color = new Color3f(.1f, 1.4f, .1f); // green light
		Vector3f light1Direction = new Vector3f(4.0f, -7.0f, -12.0f);
		DirectionalLight light1	= new DirectionalLight(light1Color, light1Direction);
		light1.setInfluencingBounds(new BoundingSphere(new Point3d(0.0,0.0,0.0), 100.0));
		scene.addChild(light1);

		// add the group of objects to the Universe
		universe.addBranchGraph(scene);
		ViewingPlatform vp = universe.getViewingPlatform();
		vp.setNominalViewingTransform();

		OrbitBehavior ob = new OrbitBehavior(canvas);
		ob.setSchedulingBounds(new BoundingSphere(new Point3d(0.0,0.0,0.0), 100.0));
		vp.setViewPlatformBehavior(ob);
	}

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		new _3_Positioning();
	}
}
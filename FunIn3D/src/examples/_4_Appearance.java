package examples;

import javax.media.j3d.Appearance;
import javax.media.j3d.BoundingSphere;
import javax.media.j3d.BranchGroup;
import javax.media.j3d.Texture;
import javax.vecmath.Point3d;

import com.sun.j3d.utils.behaviors.vp.OrbitBehavior;
import com.sun.j3d.utils.geometry.Primitive;
import com.sun.j3d.utils.geometry.Sphere;
import com.sun.j3d.utils.image.TextureLoader;
import com.sun.j3d.utils.universe.SimpleUniverse;
import com.sun.j3d.utils.universe.ViewingPlatform;

public class _4_Appearance {

	public _4_Appearance() {

		// Create the universe
		SimpleUniverse universe = new SimpleUniverse();

		// Create a structure to contain objects
		BranchGroup scene = new BranchGroup();

		// Set up the texture map
		TextureLoader loader = new TextureLoader(
			"C:\\Users\\josh\\Pictures\\SAM_2976.jpg", null);

		Texture texture = loader.getTexture();
//		texture.setBoundaryModeS(Texture.WRAP);
//		texture.setBoundaryModeT(Texture.WRAP);
//		texture.setBoundaryColor( new Color4f( 0.0f, 1.0f, 0.0f, 0.0f ) );

		// Set up the texture attributes
		// could be REPLACE, BLEND or DECAL instead of MODULATE

//		TextureAttributes texAttr = new TextureAttributes();
//		texAttr.setTextureMode(TextureAttributes.MODULATE);

		Appearance ap = new Appearance();
		ap.setTexture(texture);
//		ap.setTextureAttributes(texAttr);

		//set up the material
//		Color3f black = new Color3f(0.0f, 0.0f, 0.0f);
//		Color3f red = new Color3f(0.7f, .15f, .15f);
//		ap.setMaterial(new Material(red, black, red, black, 1.0f));

		int primflags = //Primitive.GENERATE_NORMALS +
			Primitive.GENERATE_TEXTURE_COORDS;

		Sphere sphere = new Sphere(0.5f, primflags, ap);
		scene.addChild(sphere);

		// Create lights
//		Color3f light1Color = new Color3f(1f, 1f, 1f);

//		BoundingSphere bounds =	new BoundingSphere(new Point3d(0.0,0.0,0.0), 100.0);
//		Vector3f light1Direction = new Vector3f(4.0f, -7.0f, -12.0f);
//		DirectionalLight light1 = new DirectionalLight(light1Color, light1Direction);
//		light1.setInfluencingBounds(bounds);
//		scene.addChild(light1);
//		AmbientLight ambientLight =	new AmbientLight(new Color3f(.5f,.5f,.5f));
//		ambientLight.setInfluencingBounds(bounds);
//		scene.addChild(ambientLight);

		// look towards the ball
		ViewingPlatform vp = universe.getViewingPlatform();
		vp.setNominalViewingTransform();
		OrbitBehavior ob = new OrbitBehavior();
		ob.setSchedulingBounds(new BoundingSphere(new Point3d(0.0,0.0,0.0), 100.0));
		vp.setViewPlatformBehavior(ob);
		
		// add the group of objects to the Universe
		universe.addBranchGraph(scene);
	}

	@SuppressWarnings("unused")
	public static void main(String[] args) {

		new _4_Appearance();
	}
}

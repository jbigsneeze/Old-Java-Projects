package main;

import javax.media.j3d.Appearance;
import javax.media.j3d.BranchGroup;
import javax.media.j3d.Node;
import javax.media.j3d.Texture;
import javax.media.j3d.Transform3D;
import javax.media.j3d.TransformGroup;
import javax.vecmath.Vector3d;

import com.sun.j3d.utils.geometry.Box;
import com.sun.j3d.utils.geometry.Primitive;
import com.sun.j3d.utils.image.ImageException;
import com.sun.j3d.utils.image.TextureLoader;

public class Scene
{
	public static final float WORLD_RADIUS = 80;
	
	public static BranchGroup createScene()
	{
		BranchGroup scene = new BranchGroup();

		TextureLoader loader = new TextureLoader(
			"C:/Users/josh/AppData/Local/Microsoft/Windows Mail/Stationery/Sand_Paper.jpg", null);
		Texture texture = loader.getTexture();
		Appearance ap = new Appearance();
		ap.setTexture(texture);
		float size = 20;
		Box box = new Box(size, size, size, Primitive.GENERATE_TEXTURE_COORDS, ap);
		System.out.println(box.getCollisionBounds());
		System.out.println(box.getBounds());
		TransformGroup group = new TransformGroup();
		group.addChild(box);
//		Transform3D t3d = new Transform3D();
//		group.getTransform(t3d);
//		Matrix3d m = new Matrix3d();
//		m.rotY(Math.PI/8);
//		t3d.setRotation(m);
//		group.setTransform(t3d);
		move(box, new Vector3d(15, 0, -40));
		scene.addChild(group);
		
		//textures
		TextureLoader loader0;
		TextureLoader loader1;
		TextureLoader loader2;
		TextureLoader loader3;
		TextureLoader loader4;
		TextureLoader loader5;
		try
		{
			loader0 = new TextureLoader("src/images/panorama_5.png", null);
			loader1 = new TextureLoader("src/images/panorama_3.png", null);
			loader2 = new TextureLoader("src/images/panorama_1.png", null);
			loader3 = new TextureLoader("src/images/panorama_2.png", null);
			loader4 = new TextureLoader("src/images/panorama_0.png", null);
			loader5 = new TextureLoader("src/images/panorama_4.png", null);
		}
		catch(ImageException e)
		{
			loader0 = new TextureLoader("3D/images/panorama_5.png", null);
			loader1 = new TextureLoader("3D/images/panorama_3.png", null);
			loader2 = new TextureLoader("3D/images/panorama_1.png", null);
			loader3 = new TextureLoader("3D/images/panorama_2.png", null);
			loader4 = new TextureLoader("3D/images/panorama_0.png", null);
			loader5 = new TextureLoader("3D/images/panorama_4.png", null);
		}
		Texture texture0 = loader0.getTexture();
		Texture texture1 = loader1.getTexture();
		Texture texture2 = loader2.getTexture();
		Texture texture3 = loader3.getTexture();
		Texture texture4 = loader4.getTexture();
		Texture texture5 = loader5.getTexture();
		Appearance ap0 = new Appearance();
		Appearance ap1 = new Appearance();
		Appearance ap2 = new Appearance();
		Appearance ap3 = new Appearance();
		Appearance ap4 = new Appearance();
		Appearance ap5 = new Appearance();
		ap0.setTexture(texture0);
		ap1.setTexture(texture1);
		ap2.setTexture(texture2);
		ap3.setTexture(texture3);
		ap4.setTexture(texture4);
		ap5.setTexture(texture5);
		int flag = Primitive.GENERATE_TEXTURE_COORDS;	
		Box grass = new Box(WORLD_RADIUS, 0, WORLD_RADIUS, flag, ap0);
		Box side1 = new Box(WORLD_RADIUS, WORLD_RADIUS, 0f, flag, ap1);
		Box side2 = new Box(WORLD_RADIUS, WORLD_RADIUS, 0f, flag, ap2);
		Box side3 = new Box(0f, WORLD_RADIUS, WORLD_RADIUS, flag, ap3);
		Box side4 = new Box(0f, WORLD_RADIUS, WORLD_RADIUS, flag, ap4);
		Box skies = new Box(WORLD_RADIUS, 0f, WORLD_RADIUS, flag, ap5);
		TransformGroup group0 = new TransformGroup();
		TransformGroup group1 = new TransformGroup();
		TransformGroup group2 = new TransformGroup();
		TransformGroup group3 = new TransformGroup();
		TransformGroup group4 = new TransformGroup();
		TransformGroup group5 = new TransformGroup();
		group0.addChild(grass);
		group1.addChild(side1);
		group2.addChild(side2);
		group3.addChild(side3);
		group4.addChild(side4);
		group5.addChild(skies);
		move(grass, new Vector3d(0, -WORLD_RADIUS, 0));
		move(side1, new Vector3d(0, 0, WORLD_RADIUS));
		move(side2, new Vector3d(0, 0f, -WORLD_RADIUS));
		move(side3, new Vector3d(WORLD_RADIUS, 0, 0));
		move(side4, new Vector3d(-WORLD_RADIUS, 0, 0));
		move(skies, new Vector3d(0, WORLD_RADIUS, 0));
		scene.addChild(group0);
		scene.addChild(group1);
		scene.addChild(group2);
		scene.addChild(group3);
		scene.addChild(group4);
		scene.addChild(group5);
		
		return scene;
	}

	public static void move(Node p, Vector3d ds)
	{
		Transform3D t3d = new Transform3D();
		((TransformGroup) p.getParent()).getTransform(t3d);
		Vector3d v = new Vector3d();
		t3d.get(v);
		v.add(ds);
		t3d.setTranslation(v);
		((TransformGroup) p.getParent()).setTransform(t3d);

//		if(p.getCollisionBounds() != null)
//		{
//			Bounds b = p.getCollisionBounds();
//			b.transform(t3d);
//			p.setCollisionBounds(b);
//		}
	}
}
package examples;

import com.sun.j3d.utils.universe.SimpleUniverse;
import com.sun.j3d.utils.geometry.ColorCube;

import javax.media.j3d.BranchGroup;

public class _1_Hello3D
{
	public _1_Hello3D() {
		SimpleUniverse universe = new SimpleUniverse();

		BranchGroup group = new BranchGroup();

		group.addChild(new ColorCube(0.3));

		universe.getViewingPlatform().setNominalViewingTransform();

		universe.addBranchGraph(group);
	}

	@SuppressWarnings("unused")
	public static void main( String[] args ) {
		new _1_Hello3D();
	}
}
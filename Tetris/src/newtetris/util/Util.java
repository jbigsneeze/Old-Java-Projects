package newtetris.util;

import java.awt.Point;
import java.awt.geom.Point2D;

import newtetris.pieces.I;
import newtetris.pieces.J;
import newtetris.pieces.L;
import newtetris.pieces.O;
import newtetris.pieces.S;
import newtetris.pieces.T;
import newtetris.pieces.Z;

public class Util
{
	/**
	 * Convenience method that does an effectual cast. Also useful for performing
	 * a "deep copy" operation on an array that {@code Object.clone()} does not do.
	 * @param p2ds - a {@code Point2D} array to cast from
	 * @return a rounded {@code Point} array
	 */
	public static Point[] convert(Point2D[] p2ds)
	{
		Point[] pts = new Point[p2ds.length];
		for(int i = 0; i < p2ds.length; i++)
		{
			if(p2ds[i] != null)
				pts[i] = new Point((int) p2ds[i].getX(), (int) p2ds[i].getY());
		}
		return pts;
	}
	
	public static Class<?> getPieceFromID(int id)
	{
			 if(id == 0) return I.class;
		else if(id == 1) return J.class;
		else if(id == 2) return L.class;
		else if(id == 3) return O.class;
		else if(id == 4) return S.class;
		else if(id == 5) return T.class;
		else if(id == 6) return Z.class;
		
		return null;
	}
}
package swing;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import java.awt.geom.Point2D.Double;
import java.awt.geom.Rectangle2D;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

@SuppressWarnings("serial")
public class ZoomDemo extends JPanel implements Runnable {

	private AffineTransform tx = new AffineTransform();

	private Rectangle2D.Double rect1 = new Rectangle2D.Double(100, 100, 30, 60);
	private Rectangle2D.Double rect2 = new Rectangle2D.Double(150, 250, 60, 40);
	private Point2D.Double ul1 = new Point2D.Double(100,100);
	private Point2D.Double lr1 = new Point2D.Double(130,160);
	private Point2D.Double ul2 = new Point2D.Double(150,250);
	private Point2D.Double lr2 = new Point2D.Double(210,290);
	private Point2D.Double ul1t = (Double) ul1.clone(), lr1t = (Double) lr1.clone(),
		ul2t = (Double) ul2.clone(), lr2t = (Double) lr2.clone();
	private int x,y;
	
	public ZoomDemo() {
		this.addMouseWheelListener(new ZoomHandler());
		this.addMouseMotionListener(new MouseMotionAdapter()
		{
			@Override
			public void mouseMoved(MouseEvent e)
			{
				x = e.getX();
				y = e.getY();
				repaint();
			}
		});
	}

	@Override
	public void paint(Graphics g) {
		super.paint(g);
		Graphics2D g2 = (Graphics2D) g;
		
//		g2.setColor(Color.RED);
//		g2.draw(tx.createTransformedShape(rect1));
//		g2.setColor(Color.BLUE);
//		g2.draw(tx.createTransformedShape(rect2));
		
		g2.setColor(Color.RED);
		g2.drawRect((int)ul1t.x, (int)ul1t.y, (int)(lr1t.x - ul1t.x), (int)(lr1t.y - ul1t.y));
		g2.setColor(Color.BLUE);
		g2.drawRect((int)ul2t.x, (int)ul2t.y, (int)(lr2t.x - ul2t.x), (int)(lr2t.y - ul2t.y));
		
		g2.setColor(Color.DARK_GRAY);
		g2.drawRect(x, y, 4, 4);
	}

	private class ZoomHandler implements MouseWheelListener {

		double scale = 1.0;

		@Override
		public void mouseWheelMoved(MouseWheelEvent e) {
			if (e.getScrollType() == MouseWheelEvent.WHEEL_UNIT_SCROLL) {

				Point2D p1 = e.getPoint();
				Point2D p2 = null;
				try {
					p2 = tx.inverseTransform(p1, null);
				} catch (NoninvertibleTransformException ex) {
					// should not get here
					ex.printStackTrace();
					return;
				}

				scale -= (0.1 * e.getWheelRotation());
				scale = Math.max(0.1, scale);

				tx.setToIdentity();
				tx.translate(p1.getX(), p1.getY());
				tx.scale(scale, scale);
				tx.translate(-p2.getX(), -p2.getY());

				tx.transform(ul1, ul1t);
				tx.transform(lr1, lr1t);
				tx.transform(ul2, ul2t);
				tx.transform(lr2, lr2t);
				
				ZoomDemo.this.revalidate();
				ZoomDemo.this.repaint();
			}
		}
	}

	@Override
	public void run() {
		JFrame f = new JFrame("Zoom Demo");
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.getContentPane().add(this);
		f.setSize(600, 600);
		f.setLocationRelativeTo(null);
		f.setVisible(true);
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new ZoomDemo());
	}
}
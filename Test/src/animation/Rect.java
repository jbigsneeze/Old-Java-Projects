package animation;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Rect extends JPanel implements ActionListener {
	private static final long serialVersionUID = 1L;
	private Timer timer;
	private double angle = 0;
	private double scale = 1;
	private double delta = 0.01;
	private Rectangle.Double r = new Rectangle.Double(20, 20, 200, 200);
	public Rect() {
		timer = new Timer(10, this);
		timer.start();
	}

	@Override
	public void paint(Graphics g) {
		super.paint(g);
		int h = getHeight();
		int w = getWidth();

		Graphics2D g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

		g2d.translate(w / 2, h / 2);
		g2d.rotate(angle);
		g2d.scale(scale, scale);

		g2d.fill(r);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (scale < 0.01) {
			delta = -delta;
		} else if (scale > 0.99) {
			delta = -delta;
		}

		scale += delta;
		angle += 0.01;

		repaint();
	}

	public static void main(String[] args) {

		JFrame frame = new JFrame("Moving Rectangle");
		frame.add(new Rect());
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(420, 250);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
}
package mandelbrot;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.WindowConstants;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public final class GUI extends JFrame
{
	public static final int PANEL_SIZE = 992; //must be divisible by 4
	private List<Line2D.Double> lines;
	private Canvas canvas;
	private JLabel progressLabel = new JLabel("");

	public GUI(Mandelbrot m)
	{
		canvas = new Canvas(m);
		lines = m.generatePoints(canvas.tlClip, canvas.brClip);
		setContentPane(setupPanel(m));
		setTitle("Mandelbrot");
		pack();
		setVisible(true);
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	}

	private JPanel setupPanel(final Mandelbrot m)
	{
		SpinnerModel resModel = new SpinnerNumberModel(m.getResolution(), 2, Integer.MAX_VALUE, 1);
		JSpinner resSpinner = new JSpinner(resModel);
		resSpinner.addChangeListener(new ChangeListener()
		{
			@Override
			public void stateChanged(ChangeEvent e)
			{
				m.setResolution((int) ((JSpinner) e.getSource()).getValue());
				refresh(m);
			}
		});
		JLabel resolution = new JLabel("Resolution:");
		JPanel resPanel = new JPanel();
		resPanel.add(resolution);
		resPanel.add(resSpinner);

		SpinnerModel betaModel = new SpinnerNumberModel(m.getBeta(), 1, Integer.MAX_VALUE, 1);
		JSpinner betaSpinner = new JSpinner(betaModel);
		betaSpinner.addChangeListener(new ChangeListener()
		{
			@Override
			public void stateChanged(ChangeEvent e)
			{
				m.setBeta((int) ((JSpinner) e.getSource()).getValue());
				refresh(m);
			}
		});
		JLabel betaLabel = new JLabel("Beta value:");
		JPanel betaPanel = new JPanel();
		betaPanel.add(betaLabel);
		betaPanel.add(betaSpinner);

		JPanel progressPanel = new JPanel();
		progressPanel.add(progressLabel);

		JPanel sidePanel = new JPanel(new BorderLayout(10, 10));
		sidePanel.add(betaPanel, BorderLayout.NORTH);
		sidePanel.add(resPanel);
		sidePanel.add(progressPanel, BorderLayout.SOUTH);
		JPanel mainPanel = new JPanel();
		mainPanel.add(sidePanel);
		mainPanel.add(canvas);
		return mainPanel;
	}

	void refresh(final Mandelbrot m)
	{
		new Thread(new Runnable()
		{
			@Override
			public void run()
			{
				lines = m.generatePoints(canvas.tlClip, canvas.brClip);
				canvas.repaint();
			}
		}).start();
	}

	void updateProgress(final String text)
	{
		progressLabel.setText(text);
	}

	private final class Canvas extends JPanel
	{
		final Point2D.Double tl = new Point2D.Double(0, 0);
		final Point2D.Double br = new Point2D.Double(PANEL_SIZE, PANEL_SIZE);
		volatile Point2D.Double tlClip = new Point2D.Double(0, 0);
		volatile Point2D.Double brClip = new Point2D.Double(PANEL_SIZE, PANEL_SIZE);
		AffineTransform t = new AffineTransform();
		Ellipse2D.Double backgroundCircle = new Ellipse2D.Double(0, 0, PANEL_SIZE, PANEL_SIZE);
		int prevX, prevY;
		double scale = 1;

		Canvas(final Mandelbrot m)
		{
			setPreferredSize(new Dimension(PANEL_SIZE, PANEL_SIZE));
			addMouseListener(new MouseAdapter()
			{
				@Override
				public void mouseEntered(MouseEvent e)
				{
					requestFocusInWindow();
				}
			});
			addMouseMotionListener(new MouseAdapter()
			{
				@Override
				public void mouseMoved(MouseEvent e)
				{
					prevX = e.getX();
					prevY = e.getY();
				}

				@Override
				public void mouseDragged(MouseEvent e)
				{
					int x = e.getX();
					int y = e.getY();
					double translateX = (x - prevX)/scale;
					double translateY = (y - prevY)/scale;
					t.translate(translateX, translateY);
					repaint();
					prevX = x;
					prevY = y;
				}
			});
			addMouseWheelListener(new MouseAdapter()
			{
				void scale(AffineTransform t, MouseWheelEvent e)
				{
					int r = e.getWheelRotation();
					Point2D p1 = e.getPoint();
					Point2D p2 = null;
					try {
						p2 = t.inverseTransform(p1, null);
					} catch (NoninvertibleTransformException ex) {
						// should not get here
						ex.printStackTrace();
						return;
					}
					t.setToIdentity();
					scale = (r < 0) ? scale * 1.1 : scale / 1.1;
					t.translate(p1.getX(), p1.getY());
					t.scale(scale, scale);
					t.translate(-p2.getX(), -p2.getY());
				}

				@Override
				public void mouseWheelMoved(MouseWheelEvent e)
				{
					scale(t, e);
					int res = (int) (scale * 249);
					System.out.println("resolution: " + res);
					m.setResolution(res);
					refresh(m);
				}
			});
			addKeyListener(new KeyAdapter()
			{
				@Override
				public void keyPressed(KeyEvent e)
				{
					int key = e.getKeyCode();
					if(key == KeyEvent.VK_ESCAPE)
						System.exit(0);
					if(key == KeyEvent.VK_H)
					{
						reset();
					}
				}
			});
			requestFocus();
		}

		void reset()
		{
			t.setToIdentity();
			scale = 1;
			repaint();
		}

		@Override
		public void paint(Graphics g)
		{
			final long startTime = System.nanoTime();
			super.paint(g);
			Graphics2D g2d = (Graphics2D) g;
			g2d.setRenderingHint(RenderingHints.KEY_RENDERING,
				RenderingHints.VALUE_RENDER_SPEED);
			g2d.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING,
				RenderingHints.VALUE_COLOR_RENDER_SPEED);
			
			g2d.setColor(Color.GRAY);
			g2d.fill(t.createTransformedShape(backgroundCircle));

			g2d.setColor(Color.BLACK);
			for(Line2D.Double line: lines)
			{
				if(insideClip(line))
				{
					g2d.draw(t.createTransformedShape(line));
				}
			}
			
			updateProgress("Done");
			long elapsedTime = System.nanoTime() - startTime;
			System.out.printf("painting time: %.2fs\n\n", elapsedTime / 1000000000.0);
		}

		boolean insideClip(Line2D.Double point)
		{
			try
			{
				AffineTransform inv = t.createInverse();
				inv.transform(tl, tlClip);
				inv.transform(br, brClip);
			}
			catch(NoninvertibleTransformException e)
			{
				e.printStackTrace();
			}

			return point.x1 >= tlClip.x
				&& point.x1 <= brClip.x
				&& point.y1 >= tlClip.y
				&& point.y1 <= brClip.y;
		}
	}
}
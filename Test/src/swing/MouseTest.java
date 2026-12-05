package swing;

import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class MouseTest extends JPanel implements MouseListener
{
	private JButton b;
	
	public MouseTest()
	{
		b = new JButton("hi");
		add(b);
		b.addMouseListener(this);
	}
	
	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		g.fillRect(30, 30, 50, 50);
	}

	@Override
	public void mouseClicked(MouseEvent arg0)
	{
		System.out.println("MouseTest.mouseClicked()");
	}

	@Override
	public void mouseEntered(MouseEvent arg0)
	{
		System.out.println("MouseTest.mouseEntered()");
	}

	@Override
	public void mouseExited(MouseEvent arg0)
	{
		System.out.println("MouseTest.mouseExited()");
	}

	@Override
	public void mousePressed(MouseEvent arg0)
	{
		System.out.println("MouseTest.mousePressed()");
		System.out.println("button " + arg0.getButton());
		repaint();
	}

	@Override
	public void mouseReleased(MouseEvent arg0)
	{
		System.out.println("MouseTest.mouseReleased()");
	}
	
	public static void main(String[] args)
	{
		MouseTest test = new MouseTest();
		JFrame frame = new JFrame();
		
		frame.add(test);
		frame.setTitle("Mouse Event Test");
		frame.setSize(300, 300);

		test.b.setLocation(25, 56);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
}

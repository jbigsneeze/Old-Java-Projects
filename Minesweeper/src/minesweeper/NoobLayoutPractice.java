package minesweeper;

import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class NoobLayoutPractice extends JFrame
{
	private JButton b1;
	private JButton b2;
	private JButton b3;
	private JPanel panel = new JPanel();

	public NoobLayoutPractice()
	{
		b1 = new JButton("one");
		b2 = new JButton("two");
		b3 = new JButton("three");
		b1.setBounds(0, 0, 150, 20);
		b2.setBounds(0, 50, 150, 20);
		b3.setBounds(0, 100, 150, 20);

		panel.setBackground(Color.GRAY);
		panel.setBounds(450,0,150,600);
		panel.setLayout(new GridLayout(5, 1));
		panel.add(b1);
		panel.add(b2);
		panel.add(b3);

		Container cont = getContentPane();
		cont.setLayout(null);
		cont.add(panel);
	}

	public static void main(String[] args)
	{
		NoobLayoutPractice obj = new NoobLayoutPractice();
		obj.setTitle("Test");
		obj.setSize(618, 645);
		obj.setLocationRelativeTo(null);
		obj.setDefaultCloseOperation(EXIT_ON_CLOSE);
		obj.setVisible(true);
	}
}
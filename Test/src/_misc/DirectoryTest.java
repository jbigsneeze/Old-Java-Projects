package _misc;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

public class DirectoryTest
{
	private JTextField field = new JTextField();
	private String path = "";
	private JLabel label1 = new JLabel();
	private JLabel label2 = new JLabel();
	private JLabel label3 = new JLabel();
	
	public DirectoryTest()
	{
		
		field.addKeyListener(new KeyAdapter()
		{
			@Override
			public void keyTyped(KeyEvent e)
			{
				path = field.getText();
				char c = e.getKeyChar();
				if(c != KeyEvent.VK_BACK_SPACE)
					path += c;
				File file = new File(path);
				label1.setText("Exists: " + file.exists());
				label2.setText("Absolute path: " + file.getAbsolutePath() + '\\');
				label3.setText("Name of specified folder: " + file.getName());
			}
		});
		
		JPanel panel = new JPanel();
		panel.setPreferredSize(new Dimension(500, 120));
		panel.setLayout(new GridLayout(4, 1, 5, 5));
		panel.add(label1);
		panel.add(label2);
		panel.add(label3);
		panel.add(field);
		
		JFrame frame = new JFrame("Directory Test");
		frame.add(panel);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		field.requestFocus();
	}
	
	public static void io()
	{
		File file = new File("images");
		ArrayList<String> paths = new ArrayList<>();
		for(File f: file.listFiles())
		{
			String s = f.toString();
			int l = s.length();
			String type = s.substring(l - 3, l);
			if(type.equals("png") || type.equals("jpg"))
				paths.add(s);
		}
		for(String s: paths)
		{
			System.out.println(s);
		}
	}
	
	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		new DirectoryTest();
	}
}
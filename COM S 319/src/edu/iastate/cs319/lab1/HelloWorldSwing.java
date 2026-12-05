package edu.iastate.cs319.lab1;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class HelloWorldSwing extends JPanel {
	private static final long serialVersionUID = 1L;
	public static final int FRAME_WIDTH = 370;
	public static final int FRAME_HEIGHT = 220;
	private int size = 8;
	private int style = Font.PLAIN;
	private boolean isRed = false;
	private JLabel label = new JLabel("Hello World!");

	private JPanel createJPanel(Component ... components) {
		JPanel panel = new JPanel();
		for (Component component : components) {
			panel.add(component);
		}
		return panel;
	}

	private HelloWorldSwing() {
		setLayout(new BorderLayout());
		add(setupTop(), BorderLayout.NORTH);
		add(setupMiddle(), BorderLayout.CENTER);
		add(setupBottom(), BorderLayout.SOUTH);
	}

	private JPanel setupTop() {
		label.setFont(new Font("Arial", style, size));
		JLabel textLabel = new JLabel("Text:");
		JTextField field = new JTextField("Hello World!");
		field.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				label.setText(field.getText());
			}
		});
		JComboBox<String> sizes = new JComboBox<>();
		sizes.addItem("Tiny");
		sizes.addItem("Small");
		sizes.addItem("Medium");
		sizes.addItem("Large");
		sizes.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				switch (sizes.getSelectedIndex()) {
					case 0:
						size = 8;
						break;
					case 1:
						size = 12;
						break;
					case 2:
						size = 20;
						break;
					case 3:
						size = 28;
						break;
				}
				label.setFont(new Font("Arial", style, size));
			}
		});
		JPanel topPanel = createJPanel(textLabel, field, sizes, new JLabel());
		topPanel.setLayout(new GridLayout(1, 4, 10, 10));
		topPanel.setMinimumSize(new Dimension(FRAME_WIDTH, (int) topPanel.getPreferredSize().getHeight()));
//		topPanel.setBackground(Color.CYAN);
		return topPanel;
	}

	private JPanel setupMiddle() {
		JRadioButton plain = new JRadioButton("Plain");
		plain.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				style = Font.PLAIN;
				label.setFont(new Font("Arial", style, size));
			}
		});
		JRadioButton bold = new JRadioButton("Bold");
		bold.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				style = Font.BOLD;
				label.setFont(new Font("Arial", style, size));
			}
		});
		JRadioButton italic = new JRadioButton("Italic");
		italic.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				style = Font.ITALIC;
				label.setFont(new Font("Arial", style, size));
			}
		});
		JRadioButton boldItalic = new JRadioButton("Bold Italic");
		boldItalic.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				style = Font.BOLD + Font.ITALIC;
				label.setFont(new Font("Arial", style, size));
			}
		});
		ButtonGroup group = new ButtonGroup();
		group.add(plain);
		group.add(bold);
		group.add(italic);
		group.add(boldItalic);
		JPanel midLeft = createJPanel(plain, bold, italic, boldItalic);
		midLeft.setLayout(new BoxLayout(midLeft, BoxLayout.Y_AXIS));
//		midLeft.setBackground(Color.ORANGE);
		JPanel midRight = createJPanel(label);
//		midRight.setBackground(Color.PINK);
		midRight.setMaximumSize(midRight.getPreferredSize());
		midRight.setLayout(new BoxLayout(midRight, BoxLayout.X_AXIS));
		JPanel middlePanel = createJPanel(midLeft, midRight); // !!!NOTES!!! Using label instead of midRight with middlePanel having GridBagLayout looks good, but still messes with topPanel.
		middlePanel.setLayout(new GridLayout(0, 2));
		return middlePanel;
	}

	private JPanel setupBottom() {
		JButton showButton = new JButton("Show!");
		showButton.setMaximumSize(showButton.getPreferredSize());
		showButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				isRed = !isRed;
				if(isRed)
					label.setForeground(Color.RED);
				else
					label.setForeground(Color.BLACK);
			}
		});
		JButton exitButton = new JButton("Exit");
		exitButton.setMaximumSize(exitButton.getPreferredSize());
		exitButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		JPanel showButtonPanel = createJPanel(showButton);
		JPanel exitButtonPanel = createJPanel(exitButton);
		JPanel bottomPanel = createJPanel(showButtonPanel, exitButtonPanel);
		bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.X_AXIS));
		return bottomPanel;
	}

	public static void main(String[] args) {
		JFrame f = new JFrame("HelloWorldSwing!");
		f.setContentPane(new HelloWorldSwing());
		f.setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));
		f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		f.setResizable(false); 
		f.pack();
		f.setLocationRelativeTo(null);
		f.setVisible(true);
	}
}
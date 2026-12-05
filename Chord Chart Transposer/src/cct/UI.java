package cct;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class UI
{
	private JEditorPane editorPane = new JEditorPane();
	private JButton keyUp = new JButton("Up a key");
	private JButton keyDown = new JButton("Down a key");
	private JComboBox<String> flatsOrSharps = new JComboBox<>();
	private JSpinner fontSize = new JSpinner();
	
	public UI(Transposer t)
	{
		buildComponents(t);
		JFrame frame = new JFrame("Chord Chart Transposer");
		frame.add(buildPanel(frame));
		frame.setResizable(false);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		frame.pack();
		frame.setLocation(5,5);
		frame.setVisible(true);
	}
	
	private void buildComponents(Transposer t)
	{
		keyUp.addActionListener(new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent arg0)
			{
				t.transpose(1);
			}
		});
		keyDown.addActionListener(new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent arg0)
			{
				t.transpose(-1);
//				Transposer.isLyricLine(new StringBuilder(editorPane.getText()), 0);
			}
		});
		flatsOrSharps.addItem("Flats");
		flatsOrSharps.addItem("Sharps");
		flatsOrSharps.addActionListener(new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent event)
			{
				t.setSharps(((JComboBox) event.getSource()).getSelectedIndex() == 1);
			}
		});
		SpinnerModel model = new SpinnerNumberModel(16, 8, 30, 1);
		model.addChangeListener(new ChangeListener()
		{
			@Override
			public void stateChanged(ChangeEvent e)
			{
				Font font = editorPane.getFont();
				int size = (int) fontSize.getValue();
				editorPane.setFont(new Font(font.getName(), font.getStyle(), size));
			}
		});
		fontSize.setModel(model);
	}
	
	private JPanel buildPanel(JFrame frame)
	{
		JButton help = new JButton("Help");
		help.addActionListener(new ActionListener()
		{
			@Override
			public void actionPerformed(ActionEvent e)
			{
				String helpText = 
					"D\n" + 
					"Jesus love me, this I know\n" + 
					"A                     D\n" + 
					"For the Bible tells me so\n" + 
					"D\n" + 
					"Little ones to Him belong\n" + 
					"G              D                 A         D\n" + 
					"They are weak, but He is strong";
				JOptionPane.showMessageDialog(frame, helpText, "Format Example",
					JOptionPane.PLAIN_MESSAGE);
			}
		});
		
		JPanel menuItems = new JPanel();
		menuItems.add(keyUp);
		menuItems.add(keyDown);
		menuItems.add(new JLabel("     Key display:"));
		menuItems.add(flatsOrSharps);
		menuItems.add(new JLabel("     Font size:"));
		menuItems.add(fontSize);
		
		JPanel menuBar = new JPanel(new BorderLayout());
		menuBar.add(menuItems, BorderLayout.WEST);
		menuBar.add(new JPanel().add(help).getParent(), BorderLayout.EAST);
		
		editorPane.setPreferredSize(new Dimension(800, 953));
		editorPane.setFont(new Font("Courier New", Font.BOLD, 16));
		
		JScrollPane scrollPane = new JScrollPane(editorPane);
		
		JPanel editorPanel = new JPanel();
		editorPanel.add(scrollPane);
		
		JPanel panel = new JPanel(new BorderLayout());
		panel.add(menuBar, BorderLayout.NORTH);
		panel.add(editorPanel, BorderLayout.SOUTH);
		return panel;
	}
	
	String getEditorText()
	{
		return editorPane.getText();
	}
	
	void setEditorText(String text)
	{
		editorPane.setText(text);
	}
}

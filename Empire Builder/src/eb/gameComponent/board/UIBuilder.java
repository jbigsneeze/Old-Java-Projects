package eb.gameComponent.board;

import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.OverlayLayout;
import javax.swing.border.EmptyBorder;

import eb.Player;

public final class UIBuilder
{
	static JPanel buildButtonPanel()
	{
		MilePost[][] map = Map.getMap();
		Dimension panelSize = new Dimension(1170, 770);
		GridLayout layout = new GridLayout(Map.NODE_ROWS, Map.NODE_COLS/2, 15, 8);

		JPanel pinkButtonPanel = new JPanel(layout);
		pinkButtonPanel.setName("pink");
		pinkButtonPanel.setOpaque(false);
		pinkButtonPanel.setBorder(new EmptyBorder(0,18,10,0));
		pinkButtonPanel.setPreferredSize(panelSize);

		JPanel greenButtonPanel = new JPanel(layout);
		greenButtonPanel.setName("green");
		greenButtonPanel.setOpaque(false);
		greenButtonPanel.setBorder(new EmptyBorder(10,0,0,18));
		greenButtonPanel.setPreferredSize(panelSize);

		for(int y = 0; y < Map.NODE_ROWS; y++)
			for(int x = 0; x < Map.NODE_COLS/2; x++)
			{
				greenButtonPanel.add(map[y][x*2]);
				pinkButtonPanel.add(map[y][x*2 + 1]);
			}

		JPanel buttonPanel = new JPanel();
		buttonPanel.setOpaque(false);
		buttonPanel.setBorder(new EmptyBorder(75,0,0,0));
		buttonPanel.setLayout(new OverlayLayout(buttonPanel));
		buttonPanel.add(greenButtonPanel);
		buttonPanel.add(pinkButtonPanel);
		buttonPanel.addMouseMotionListener(new MouseAdapter()
		{
			@Override
			public void mouseMoved(MouseEvent e)
			{
				int mouseX = e.getX();
				int mouseY = e.getY();
				System.out.println("x: "+ mouseX);
				System.out.println("y: "+ mouseY);
			}
		});
		
		return buttonPanel;
	}
	
	private static JPanel buildMissionCardPanel()
	{
		JPanel panel = new JPanel()
		{
			{
				setOpaque(false);
			}
			
			@Override
			protected void paintComponent(Graphics g)
			{
				super.paintComponent(g);
				Graphics2D g2d = (Graphics2D) g;
				int x = 630;
				int y = 796;
				int gap = 8;
				g2d.drawImage(UI.MISSION_CARD_FRONT, x, y, null);
				g2d.drawImage(UI.MISSION_CARD_FRONT,
					x + UI.MISSION_CARD_FRONT.getWidth() + gap, y, null);
				g2d.drawImage(UI.MISSION_CARD_FRONT,
					x + UI.MISSION_CARD_FRONT.getWidth()*2 + gap*2, y, null);
			}
		};
		return panel;
	}
	
	static Frame buildFrame(Player[] party)
	{
		Frame frame = new Frame("Empire Builder");
		frame.setLayout(new OverlayLayout(frame));
		frame.add(new GameBoardPanel(party));
		frame.add(buildMissionCardPanel());
		frame.setResizable(false);
		frame.addWindowListener(new WindowAdapter()
		{
			@Override
			public void windowClosing(WindowEvent arg0)
			{
				//TODO are you sure? (save game / abandon)
				System.exit(0);
			}
		});
		frame.pack();
		frame.setLocationRelativeTo(null);
		try	{ // TODO put all hard-coded file paths in the same place
			frame.setIconImage(ImageIO.read(new File("resources/images/icon.png")));
		} catch (IOException e)	{}
		frame.setVisible(true);
		frame.requestFocusInWindow();
		return frame;
	}
}
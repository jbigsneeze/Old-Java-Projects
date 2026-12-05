package eb.gameComponent.board;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;

import javax.swing.JPanel;

import eb.Player;
import eb.gameComponent.MissionCard;

final class GameBoardPanel extends JPanel
{
	private int mouseX, mouseY;
	private Player[] party;

	GameBoardPanel(Player[] party)
	{
		this.party = party;
		setPreferredSize(new Dimension(UI.USA_MAP.getWidth(), UI.USA_MAP.getHeight()));
		JPanel buttonPanel = UIBuilder.buildButtonPanel();
		buttonPanel.setName("buttonPanel");
		this.setName("GameBoardPanel");
		add(buttonPanel);
		setOpaque(false);
	}

	private void paintCity(Graphics2D g2d, MilePost[][] map, int size, boolean isMajor)
	{
		for(Point p: Map.getCities(size))
		{
			MilePost t = map[p.y][p.x];
			if(isMajor && t.getCitySize() != 4)
				continue;
			int tx = t.getX() + t.getParent().getX() + t.getParent().getParent().getX();
			int ty = t.getY() + t.getParent().getY() + t.getParent().getParent().getY();
			int x = tx + t.getWidth()/2 - UI.CITIES[size-1].getWidth()/2;
			int y = ty + t.getHeight()/2 - UI.CITIES[size-1].getHeight()/2;
			g2d.drawImage(UI.CITIES[size-1], x, y, null);
		}
	}

	private void paintCardText(Graphics2D g2d, String text, Font font, int yOffset, int c, int m)
	{
		int x = 630;
		int dx = UI.MISSION_CARD_FRONT.getWidth() + 8;
		int y = 796;
		int yo = 63;
		int xf;

		int w = (int) font.getStringBounds(text, g2d.getFontRenderContext()).getWidth();
		xf = UI.MISSION_CARD_FRONT.getWidth()/2 - w/2;
		g2d.setFont(font);
		g2d.drawString(text, x + xf + dx*c, y + yOffset + yo*m);
	}

	@Override
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		g2d.drawImage(UI.USA_MAP, 0, 0, null);

		MilePost[][] map = Map.getMap();
		paintCity(g2d, map, 1, false);
		paintCity(g2d, map, 2, false);
		paintCity(g2d, map, 3, true);

		for(Player player: party)
		{
			g2d.setColor(player.getColor());
			for(Track track: player.getTrack())
			{
				int offsetX = 56;
				int offsetY = 85;
				int x1 = track.getMilePosts(0).getX() + offsetX;
				int y1 = track.getMilePosts(0).getY() + offsetY;
				int x2 = track.getMilePosts(1).getX() + offsetX;
				int y2 = track.getMilePosts(1).getY() + offsetY;
				g2d.drawLine(x1, y1, x2, y2);
			}
			MissionCard[] cards = player.getMissionCards();
			Font cityFont = new Font("Calibri", Font.BOLD, 12);
			Font font = new Font("Calibri", Font.PLAIN, 11);
			for(int c = 0; c < 3; c++)
			{
				for(int m = 0; m < 3; m++)
				{
					g2d.setColor(Color.RED);
					paintCardText(g2d, cards[c].getMission(m).getCity(), cityFont, 24, c, m);

					g2d.setColor(Color.BLACK);
					String pay = "$" + cards[c].getMission(m).getPay() + " M";
					paintCardText(g2d, pay, font, 40, c, m);

					paintCardText(g2d, cards[c].getMission(m).getCommodity(), font, 52, c, m);
				}
			}
		}
		g2d.setColor(Color.BLUE);
		g2d.drawLine(0, mouseY, UI.USA_MAP.getWidth(), mouseY);
		g2d.drawLine(mouseX, 0, mouseX, UI.USA_MAP.getHeight());
	}
}
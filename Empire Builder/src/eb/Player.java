package eb;

import java.awt.Color;
import java.util.ArrayList;

import eb.gameComponent.MissionCard;
import eb.gameComponent.board.MilePost;
import eb.gameComponent.board.Track;
import eb.gameComponent.train.Freight;
import eb.gameComponent.train.IllegalUpgradeException;
import eb.gameComponent.train.Train;

public final class Player
{
	public final String name;
	
	private ArrayList<Track> track = new ArrayList<>();
	private int money;
	private Train train;
	private MissionCard[] missionCards = new MissionCard[3];
	private Color color;
	
	Player(String name, Color color)
	{
		this.name = name;
		this.color = color;
		money = 40;
	}
	
	void placeTrain(MilePost node)
	{
		train = new Freight(node, null, null);
	}
	
	void upgradeTrain(int choice)
	{
		try	{
			train = train.upgrade(choice);
		} catch (IllegalUpgradeException e) {
			// TODO handle 
			System.err.println("ARGGG");
		}
	}
	
	Train getTrain()
	{
		return train;
	}
	
	public ArrayList<Track> getTrack()
	{
		return track;
	}
	
	void buildTrack(MilePost mp0, MilePost mp1)
	{
		track.add(new Track(mp0, mp1));
	}
	
	int getMoney()
	{
		return money;
	}
	
	public Color getColor()
	{
		return color;
	}
	
	public void transact(int amount)
	{
		money += amount;
	}
	
	public MissionCard[] getMissionCards()
	{
		return missionCards;
	}
	
	@Override
	public String toString()
	{
		return String.format("%s has $%d million", name, money);
	}
}
package eb;

import java.awt.Color;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import eb.gameComponent.Bank;
import eb.gameComponent.Mission;
import eb.gameComponent.MissionCard;
import eb.gameComponent.board.Map;
import eb.gameComponent.board.UI;

public final class EBuilder
{
	public final int MONEY_GOAL;

	private Player[] party;
	private ArrayList<MissionCard> deck = new ArrayList<>();
	private ArrayList<MissionCard> discard = new ArrayList<>();
	EBuilder(String[] players, int moneyGoal)
	{
		MONEY_GOAL = moneyGoal;
		party = new Player[players.length];
		for(int i = 0; i < players.length; i++)
			party[i] = new Player(players[i], Color.GREEN.darker());
		
		try {
			Map.setupMap();
			readCards();
		} catch (FileNotFoundException e) {
			UI.showErrorMessage(e.getMessage());
			System.exit(1);
		}
		shuffleDeck();

		for(Player player: party)
		{
			MissionCard[] mcs = player.getMissionCards();
			mcs[0] = deck.remove(0);
			mcs[1] = deck.remove(0);
			mcs[2] = deck.remove(0);
		}
		UI.setupUI(party);
	}
	
	private void readCards() throws FileNotFoundException
	{
		Scanner cardReader = new Scanner(new File("resources/data/mission cards.txt"));
		while(cardReader.hasNextLine())
		{
			String[][] tokens = new String[4][];
			Mission[] missions = new Mission[3];
			for(int i = 0; i < 4; i++)
			{
				String line = cardReader.nextLine();
				if(!Character.isLetterOrDigit(line.charAt(0)))
				{
					deck.add(new MissionCard(missions[0], missions[1], missions[2]));
					continue;
				}
				tokens[i] = line.split(" ");
				String city = "";
				for(int ii = 2; ii < tokens[i].length; ii++)
					city += (tokens[i][ii] + " ");
				missions[i] = new Mission(
					city.trim(), Integer.parseInt(tokens[i][1]), tokens[i][0]);
			}
		}
		cardReader.close();
	}

	private void shuffleDeck()
	{
		ArrayList<MissionCard> temp = new ArrayList<>();
		Random rand = new Random();
		int size = deck.size();
		for(int i = 0; i < size; i++)
		{
			int ir = rand.nextInt(deck.size());
			temp.add(deck.remove(ir));
		}
		deck = temp;
	}

	private boolean isGameEnd()
	{
//		if(party.length == 1)
//			return true;
		for(Player player: party)
		{
			boolean moneyGoal = player.getMoney() - Bank.getDebt(player) >= MONEY_GOAL;
			boolean fiveMajorCities = false; // TODO
			if(moneyGoal && fiveMajorCities)
				return true;
		}
		return false;
	}

	void run()
	{
//		while(!isGameEnd())
//		{
//			
//		}
		
		Map.buildTrack(party[0]);
	}
}
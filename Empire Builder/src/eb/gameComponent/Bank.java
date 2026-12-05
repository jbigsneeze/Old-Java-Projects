package eb.gameComponent;

import java.util.EnumMap;
import java.util.HashMap;

import eb.Player;

public final class Bank
{
	public static final double INTEREST_RATE = 1.00;
	
	private static HashMap<Player, Integer> debtors = new HashMap<>();
	private static EnumMap<Cargo, Integer> commodities = new EnumMap<>(Cargo.class);
	
	static {
		for(Cargo c: Cargo.values())
		{
			//TODO commodity quantities
			commodities.put(c, 4);
		}
	}
	
	public static void loan(Player player, int amount)
	{
		if(amount <= 0 || player == null)
			return;
		if(!debtors.containsKey(player)) // player wasn't in debt
			debtors.put(player, (int) (amount + amount*INTEREST_RATE));
		else // player already owes
		{
			int debt = debtors.get(player);
			debtors.remove(player);
			debtors.put(player, (int) (debt + amount + amount*INTEREST_RATE));
		}
		player.transact(amount);
	}
	
	public static int getDebt(Player player)
	{
		Integer i = debtors.get(player);
		if(i == null)
			return 0;
		return i;
	}
	
	public static void pay(Player player, int amount)
	{
		if(!debtors.containsKey(player))
			return;

		int debt = debtors.get(player);
		if(amount > debt)
			return;
		debtors.remove(player);
		if(amount < debt)
			debtors.put(player, debt - amount);
		player.transact(-amount);
	}
	
	public static String accountsToString()
	{
		return debtors.toString();
	}
	
	
}

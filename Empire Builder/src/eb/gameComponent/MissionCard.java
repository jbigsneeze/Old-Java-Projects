package eb.gameComponent;

public final class MissionCard
{
	private Mission[] missions = new Mission[3];

	public MissionCard(Mission m0, Mission m1, Mission m2)
	{
		missions[0] = m0;
		missions[1] = m1;
		missions[2] = m2;
	}

	public Mission getMission(int i)
	{
		return missions[i];
	}
	
	@Override
	public String toString()
	{
		return String.format("MissionCard:\n\t%s\n\t%s\n\t%s\n",
			missions[0], missions[1], missions[2]);
	}
}
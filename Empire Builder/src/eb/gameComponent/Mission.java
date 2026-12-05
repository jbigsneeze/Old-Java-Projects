package eb.gameComponent;

public class Mission
{
	private final String city;
	private final int pay;
	private final String commodity;
	
	public Mission(String city, int pay, String commodity)
	{
		this.city = city;
		this.pay = pay;
		this.commodity = commodity;
	}

	public String getCity()
	{
		return city;
	}

	public int getPay()
	{
		return pay;
	}

	public String getCommodity()
	{
		return commodity;
	}
	
	@Override
	public String toString()
	{
		return String.format("%s %d %s", city, pay, commodity);
	}
}
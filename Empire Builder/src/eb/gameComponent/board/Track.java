package eb.gameComponent.board;

public final class Track
{
	private MilePost[] mileposts = new MilePost[2];
	
	public Track(MilePost mp0, MilePost mp1)
	{
		mileposts[0] = mp0;
		mileposts[1] = mp1;
	}
	
	MilePost getMilePosts(int i)
	{
		return mileposts[i];
	}
}

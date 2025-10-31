
public class Wall
{
	private Location loc;
	private boolean trap, isWall, teleport, death;

	public Wall(Location loc)
	{
		this.loc = loc;
		isWall = true;
		trap = false;
		teleport = false;
		death = false;
	}
	public Wall(Location loc, boolean trap, boolean isWall, boolean teleport, boolean death)
	{
		this.loc = loc;
		this.trap = trap;
		this.isWall = isWall;
		this.teleport = teleport;
		this.death = death;
	}


	public int getX(){return loc.getX();}
	public int getY(){return loc.getY();}
	public Location getLoc(){return loc;}
	public boolean getTrap(){return trap;}
	public boolean isWall(){return isWall;}
	public boolean isTeleport(){return teleport;}
	public boolean isDeath(){return death;}
}
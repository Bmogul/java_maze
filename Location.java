public class Location
{

	private int x;
	private int y;

	public Location(int x, int y)
	{
		this.x = x;
		this.y = y;
	}
	public Location(Location loc)
	{
		x = loc.getX();
		y = loc.getY();
	}


	public int getX(){return x;}
	public int getY(){return y;}
	public void setX(int i){x+=i;}
	public void setY(int i){y+=i;}
	public String toString(){return "("+x+", "+y;}


}
public class Explorer
{
	private int x;
	private int y;
	private int turns;
	private Location loc;
	public final int ZERO = 1;
	public final int NINETY = 2;
	public final int ONEEIGHTY = 3;
	public final int TWOSEVENTY = 4;
	private int facing;

	public Explorer(Location loc)
	{
		this.loc = loc;
		x = loc.getX();
		y = loc.getY();
		facing = ZERO;
		turns = 0;
	}

	public int getX(){return loc.getX();}
	public int getY(){return loc.getY();}
	public int getR(){return loc.getY()/5;}
	public int getC(){return loc.getX()/5;}
	public int getPotentialX(){return x;}
	public int getPotentialY(){return y;}
	public void addTurns(int a){turns+=a;}

	public Location getLocation(){return loc;}
	public void setLocation(Location loc){this.loc = loc;}

	public int getMoves(){return turns;}

	public void move()
	{
		switch(facing)
		{
			case 1:
				loc.setX(5);

				break;
			case 2:
				loc.setY(-5);

				break;
			case 3:
				loc.setX(-5);

				break;
			case 4:
				loc.setY(5);

				break;
		}

		x = loc.getX();
		y = loc.getY();
		turns++;
	}
	public void potentialMove()
	{
		x = loc.getX();
		y = loc.getY();
		switch(facing)
		{
			case 1:
				x+=5;
				break;
			case 2:
				y-=5;
				break;
			case 3:
				x-=5;
				break;
			case 4:
				y+=5;
				break;
		}
	}
	public void turnLeft()
	{
		switch(facing)
		{
			case 1:
				facing = NINETY;
				break;
			case 2:
				facing = ONEEIGHTY;
				break;
			case 3:
				facing = TWOSEVENTY;
				break;
			case 4:
				facing = ZERO;
				break;
		}
	}
	public void turnRight()
	{
		switch(facing)
		{
			case 1:
				facing = TWOSEVENTY;
				break;
			case 2:
				facing = ZERO;
				break;
			case 3:
				facing = NINETY;
				break;
			case 4:
				facing = ONEEIGHTY;
				break;
		}
	}

	public int getFacing(){return facing;}

}
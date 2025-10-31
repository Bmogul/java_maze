import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import java.lang.*;
import java.math.*;
import java.util.*;

public class Maze
{

	private Wall[][] walls;
	Location end;
	Polygon ceiling1, ceiling2, ceiling3, floor1, floor2, floor3, left1, left2, left3, right1, right2, right3, wall1, wall2, wall3;
	public Maze(Wall[][] walls, Location end)
	{
		this.walls = walls;
		this.end = end;
	}
	public boolean canMove(Location next)
	{
		if(next == end)
			return true;
		if((next.getY()/5 >= 0 && next.getY()/5 <= walls.length) && (next.getX()/5 >= 0 && next.getX()/5 <= walls[0].length))
			return(!walls[next.getY()/5][next.getX()/5].isWall());

		return false;
	}
	public Wall[][] getWalls(){return walls;}

	public Location getEnd(){return end;}

	public void drawSurrounding(Graphics g, Explorer p)
	{
		int[] c1X={150,550,450,250};
		int[] c1Y={100,100,150,150};
		ceiling1 = new Polygon(c1X,c1Y,4);

		c1X=new int[]{250,450,400,300};
		c1Y=new int[]{150,150,175,175};
		ceiling2 = new Polygon(c1X,c1Y,4);

		c1X=new int[]{300,400,375,325};
		c1Y=new int[]{175,175,187,187};
		ceiling3 = new Polygon(c1X,c1Y,4);

		c1X=new int[]{250,650,750,150};
		c1Y=new int[]{525,525,600,600};
		floor1 = new Polygon(c1X,c1Y,4);

		c1X=new int[]{300,600,650,250};
		c1Y=new int[]{(int)487.5,(int)487.5,525,525};
		floor2 = new Polygon(c1X,c1Y,4);

		c1X=new int[]{325,575,600,300};
		c1Y=new int[]{(int)468.75,(int)468.75,(int)487.5,(int)487.5};
		floor3 = new Polygon(c1X,c1Y,4);

		c1X= new int[] {150,250,250,150};
		c1Y= new int[] {100,200,525,600};
		left1 = new Polygon(c1X,c1Y,4);

		c1X= new int[] {250,300,300,250};
		c1Y= new int[] {200,250,(int)487.5,525};
		left2 = new Polygon(c1X,c1Y,4);

		c1X= new int[] {300,325,325,300};
		c1Y= new int[] {250,275,(int)468.75,(int)487.5};
		left3 = new Polygon(c1X,c1Y,4);

		c1X= new int[] {750,650,650,750};
		c1Y= new int[] {100,200,525,600};
		right1 = new Polygon(c1X,c1Y,4);

		c1X= new int[] {650,600,600,650};
		c1Y= new int[] {200,250,(int)487.5,525};
		right2 = new Polygon(c1X,c1Y,4);

		c1X= new int[] {600,575,575,600};
		c1Y= new int[] {250,275,(int)468.75,(int)487.5};
		right3 = new Polygon(c1X,c1Y,4);

		c1X= new int[] {250,650,650,250};
		c1Y= new int[] {200,200,525,525};
		wall1 = new Polygon(c1X,c1Y,4);

		c1X= new int[] {300,600,600,300};
		c1Y= new int[] {250,250,(int)487.5,(int)487.5};
		wall2 = new Polygon(c1X,c1Y,4);

		c1X= new int[] {325,575,575,325};
		c1Y= new int[] {275,275,(int)468.75,(int)468.75};
		wall3 = new Polygon(c1X,c1Y,4);

		switch(p.getFacing())
		{
			case 1:
				g.setColor(Color.GRAY);
				g.fillPolygon(floor1);
			if(p.getC()-1 >= 0 && p.getC()+1 < walls[0].length && p.getR()+1 < walls.length && p.getR()-1 >= 0)
			{
				if(walls[p.getR()+1][p.getC()].isWall())
				{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(right1);
				}
				if(walls[p.getR()-1][p.getC()].isWall())
				{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(left1);
				}
			}
			if(p.getC()+1 < walls[0].length)
			{
				if(!walls[p.getR()][p.getC()+1].isWall())
				{
					g.setColor(Color.GRAY.darker());
					g.fillPolygon(floor2);
					if(walls[p.getR()+1][p.getC()+1].isWall())
					{
						g.setColor(Color.GRAY);
						g.fillPolygon(right2);
					}
					if(walls[p.getR()-1][p.getC()+1].isWall())
					{
						g.setColor(Color.GRAY);
						g.fillPolygon(left2);
					}
					if(p.getC()+2 < walls[0].length)
					{
					if(!walls[p.getR()][p.getC()+2].isWall())
					{
						g.setColor(Color.GRAY.darker().darker());
						g.fillPolygon(floor3);
						if(walls[p.getR()+1][p.getC()+2].isWall())
						{
							g.setColor(Color.GRAY.darker());
							g.fillPolygon(right3);
						}
						if(walls[p.getR()-1][p.getC()+2].isWall())
						{
							g.setColor(Color.GRAY.darker());
							g.fillPolygon(left3);
						}
						if(p.getC()+3 < walls[0].length)
						{
							if(walls[p.getR()][p.getC()+3].isWall())
							{
								g.setColor(Color.GRAY.darker());
								g.fillPolygon(wall3);
								g.setColor(Color.RED.darker());
								g.drawPolygon(wall3);
							}
						}
					}
					else
					{
						g.setColor(Color.GRAY);
						g.fillPolygon(wall2);
						g.setColor(Color.RED.darker());
						g.drawPolygon(wall2);
					}
				}
				}
				else
				{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(wall1);
					g.setColor(Color.RED.darker());
					g.drawPolygon(wall1);
				}
			}

				break;
			case 2:
			g.setColor(Color.GRAY);
			g.fillPolygon(floor1);
			if(p.getC()-1 >= 0 && p.getC()+1 < walls[0].length && p.getR()+1 < walls.length && p.getR()-1 >= 0)
			{
				if(walls[p.getR()][p.getC()+1].isWall())
				{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(right1);
				}
				if(walls[p.getR()][p.getC()-1].isWall())
				{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(left1);
				}
			}

			if(p.getR()-1 >= 0)
			{
			if(!walls[p.getR()-1][p.getC()].isWall())
			{
				g.setColor(Color.GRAY.darker());
				g.fillPolygon(floor2);
				if(walls[p.getR()-1][p.getC()+1].isWall())
				{
					g.setColor(Color.GRAY);
					g.fillPolygon(right2);
				}
				if(walls[p.getR()-1][p.getC()-1].isWall())
				{
					g.setColor(Color.GRAY);
					g.fillPolygon(left2);
				}
				if(p.getR()-2 >= 0)
				{
					if(!walls[p.getR()-2][p.getC()].isWall())
					{
						g.setColor(Color.GRAY.darker().darker());
						g.fillPolygon(floor3);
						if(walls[p.getR()-2][p.getC()+1].isWall())
						{
							g.setColor(Color.GRAY.darker());
							g.fillPolygon(right3);
						}
						if(walls[p.getR()-2][p.getC()-1].isWall())
						{
							g.setColor(Color.GRAY.darker());
							g.fillPolygon(left3);
						}
						if(p.getR()-3 >= 0)
						{
							if(walls[p.getR()-3][p.getC()].isWall())
							{
								g.setColor(Color.GRAY.darker());
								g.fillPolygon(wall3);
								g.setColor(Color.RED.darker());
								g.drawPolygon(wall3);
							}
						}
					}
					else
					{
						g.setColor(Color.GRAY);
						g.fillPolygon(wall2);
						g.setColor(Color.RED.darker());
						g.drawPolygon(wall2);
					}
				}
			}
			else
			{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(wall1);
					g.setColor(Color.RED.darker());
					g.drawPolygon(wall1);
			}
		}
				break;
			case 3:
			g.setColor(Color.GRAY);
			g.fillPolygon(floor1);
			if(p.getC()-1 >= 0 && p.getC()+1 < walls[0].length && p.getR()+1 < walls.length && p.getR()-1 >= 0)
			{
				if(walls[p.getR()+1][p.getC()].isWall())
				{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(left1);
				}
				if(walls[p.getR()-1][p.getC()].isWall())
				{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(right1);
				}
			}

			if(p.getC()-1 >= 0)
			{
				if(!walls[p.getR()][p.getC()-1].isWall())
				{
					g.setColor(Color.GRAY.darker());
					g.fillPolygon(floor2);
					if(walls[p.getR()+1][p.getC()-1].isWall())
					{
						g.setColor(Color.GRAY);
						g.fillPolygon(left2);
					}
					if(walls[p.getR()-1][p.getC()-1].isWall())
					{
						g.setColor(Color.GRAY);
						g.fillPolygon(right2);
					}
					if(p.getC()-2 >= 0)
					{
					if(!walls[p.getR()][p.getC()-2].isWall())
					{
						g.setColor(Color.GRAY.darker().darker());
						g.fillPolygon(floor3);
						if(walls[p.getR()+1][p.getC()-2].isWall())
						{
							g.setColor(Color.GRAY.darker());
							g.fillPolygon(left3);
						}
						if(walls[p.getR()-1][p.getC()-2].isWall())
						{
							g.setColor(Color.GRAY.darker());
							g.fillPolygon(right3);
						}
						if(p.getC()-3 >= 0)
						{
							if(walls[p.getR()][p.getC()-3].isWall())
							{
								g.setColor(Color.GRAY.darker());
								g.fillPolygon(wall3);
								g.setColor(Color.RED.darker());
								g.drawPolygon(wall3);
							}
						}
					}
					else
					{
						g.setColor(Color.GRAY);
						g.fillPolygon(wall2);
						g.setColor(Color.RED.darker());
						g.drawPolygon(wall2);
					}
				}
				}
				else
				{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(wall1);
					g.setColor(Color.RED.darker());
					g.drawPolygon(wall1);
				}
			}
				break;
			case 4:
			g.setColor(Color.GRAY);
			g.fillPolygon(floor1);
			if(p.getC()-1 >= 0 && p.getC()+1 < walls[0].length && p.getR()+1 < walls.length && p.getR()-1 >= 0)
			{
				if(walls[p.getR()][p.getC()+1].isWall())
				{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(left1);
				}
				if(walls[p.getR()][p.getC()-1].isWall())
				{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(right1);
				}
			}

			if(p.getR()+1 < walls.length)
			{
			if(!walls[p.getR()+1][p.getC()].isWall())
			{
				g.setColor(Color.GRAY.darker());
				g.fillPolygon(floor2);
				if(walls[p.getR()+1][p.getC()+1].isWall())
				{
					g.setColor(Color.GRAY);
					g.fillPolygon(left2);
				}
				if(walls[p.getR()+1][p.getC()-1].isWall())
				{
					g.setColor(Color.GRAY);
					g.fillPolygon(right2);
				}
				if(p.getR()+2 < walls.length)
				{
					if(!walls[p.getR()+2][p.getC()].isWall())
					{
						g.setColor(Color.GRAY.darker().darker());
						g.fillPolygon(floor3);
						if(walls[p.getR()+2][p.getC()+1].isWall())
						{
							g.setColor(Color.GRAY.darker());
							g.fillPolygon(left3);
						}
						if(walls[p.getR()+2][p.getC()-1].isWall())
						{
							g.setColor(Color.GRAY.darker());
							g.fillPolygon(right3);
						}
						if(p.getR()+3 < walls.length)
						{
							if(walls[p.getR()+3][p.getC()].isWall())
							{
								g.setColor(Color.GRAY.darker());
								g.fillPolygon(wall3);
								g.setColor(Color.RED.darker());
								g.drawPolygon(wall3);
							}
						}
					}
					else
					{
						g.setColor(Color.GRAY);
						g.fillPolygon(wall2);
						g.setColor(Color.RED.darker());
						g.drawPolygon(wall2);
					}
				}
			}
			else
			{
					g.setColor(Color.GRAY.brighter());
					g.fillPolygon(wall1);
					g.setColor(Color.RED.darker());
					g.drawPolygon(wall1);
			}
		}
				break;
		}


	}

}
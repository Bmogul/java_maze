import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Polygon;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
public class MazeProgram extends JPanel implements KeyListener,MouseListener
{
	JFrame frame;
	//declare an array to store the maze - Store Wall(s) in the array
	int x=0,y=0;
	Explorer player;
	Image img;
	File imgFile;
	Maze map;
	boolean finished = false;
	boolean threeD = false;
	boolean hitTrap = false;
	boolean teleported = false;
	boolean death = false;
	Location teleportPoint;

	public MazeProgram()
	{
		setBoard();
		frame=new JFrame();
		frame.add(this);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(1000,800);
		frame.setVisible(true);
		frame.addKeyListener(this);
		//this.addMouseListener(this); //in case you need mouse clicking
	}
	public void paintComponent(Graphics g)
	{
		System.out.println("paintComp");

		try{img = ImageIO.read(imgFile);}catch(Exception e){}

		super.paintComponent(g);
		g.setColor(Color.BLACK);
		g.fillRect(0,0,1000,800);

		for(int i = 0; i < map.getWalls().length; i++)
		{
			for(int j = 0; j < map.getWalls()[i].length; j++)
			{
				if(map.getWalls()[i][j].isWall())
				{
					g.setColor(Color.GRAY.darker());
					g.drawRect(map.getWalls()[i][j].getX(), map.getWalls()[i][j].getY(), 5, 5);
				}
				else
				{

					if(map.getWalls()[i][j].getTrap())
					{

						g.setColor(Color.YELLOW);
						g.fillRect(map.getWalls()[i][j].getX(), map.getWalls()[i][j].getY(), 5, 5);
					}
					else
					{
						if(map.getWalls()[i][j].isTeleport())
						{
							g.setColor(Color.BLUE);
							g.fillRect(map.getWalls()[i][j].getX(), map.getWalls()[i][j].getY(), 5, 5);
						}
						else
						{
							if(map.getWalls()[i][j].isDeath())
							{
								g.setColor(Color.RED);
								g.fillRect(map.getWalls()[i][j].getX(), map.getWalls()[i][j].getY(), 5, 5);
							}
							else
							{
								g.setColor(Color.GRAY);
								g.fillRect(map.getWalls()[i][j].getX(), map.getWalls()[i][j].getY(), 5, 5);
							}
						}

					}
				}
			}
		}

		g.setColor(Color.RED);
		g.drawRect(player.getX(), player.getY(), 5, 5);
		g.drawImage(img, 600, 10, null);

		//g.drawString(player.getMoves()+"", 100, 100);
		if(player.getMoves() >= 210)
		{
			finished = true;
			death = true;
		}
		if(!death)
		{
			g.drawString(player.getMoves()+"", 100, 100);
			if(threeD)
			map.drawSurrounding(g, player);
		}
		if(finished)
		{
			g.setFont(new Font("Monospaced", Font.PLAIN, 18));
			String endStatement = "";
			if(death)
			{
				endStatement = "YOU DIED IN THE MAZE";
			}
			else
			{
			if(player.getMoves() <= 110)
				endStatement = "I M P O S S I B L E, SCORE: "+player.getMoves();
			if(player.getMoves() > 110 && player.getMoves() <= 130)
				endStatement = "G R E A T  J O B, SCORE: "+player.getMoves();
			if(player.getMoves() > 130)
				endStatement = "B E T T E R  L U C K  N E X T  T I M E, SCORE: "+player.getMoves();
			}

			g.drawString(endStatement, 120, 120);
		}



		checkTrap(g);
		checkTeleport();
		checkDeath();

	}
	public void setBoard()
	{


		File name = new File("maze.txt");
		int r=0;

		try
		{
			imgFile = new File("arrow.png");
			BufferedReader input = new BufferedReader(new FileReader(name));
			String text;
			ArrayList<String> rows = new ArrayList<>();
			boolean start = true;
			while((text=input.readLine())!=null)
				rows.add(text);
			int xLo = 0;
			int yLo = 0;
			Wall[][] mazeDesign = new Wall[rows.size()][rows.get(0).length()];
			Location end = null;
			for(int i = 0; i < mazeDesign.length; i++)
			{
				for(int j = 0; j < mazeDesign[i].length; j++)
				{
					if(rows.get(i).charAt(j)== '#' || rows.get(i).charAt(j)== '*'|| rows.get(i).charAt(j)== 'T'|| rows.get(i).charAt(j)== 'X')
					{
						if(rows.get(i).charAt(j)== '*')
						{
							mazeDesign[i][j] = new Wall(new Location(xLo, yLo), true, false, false, false);
						}
						else
						{
							if(rows.get(i).charAt(j) == 'T')
							{
								mazeDesign[i][j] = new Wall(new Location(xLo, yLo), false, false, true, false);
							}
							else
							{
								if(rows.get(i).charAt(j) == 'X')
								{
									mazeDesign[i][j] = new Wall(new Location(xLo, yLo), false, false, false, true);
								}
								else
								{
									mazeDesign[i][j] = new Wall(new Location(xLo, yLo));
								}
							}
						}
					}
					else
					{
						if(start)
						{
							start = false;
							player = new Explorer(new Location(xLo, yLo));
							y = i;
							x = j;
						}
						if(i+1 == mazeDesign.length)
						{
							end = new Location(xLo, yLo);
						}
						mazeDesign[i][j] = new Wall(new Location(xLo, yLo), false, false, false, false);
					}
					xLo+=5;
				}
				yLo+=5;
				xLo = 0;
			}

			map = new Maze(mazeDesign, end);

		}
		catch (IOException io)
		{
			System.err.println("File error");
		}

		setWalls();
	}

	public void setWalls()
	{
		threeD = true;
	}

	public void keyPressed(KeyEvent e)
	{
		if(!finished)
		{
		if(e.getKeyCode()==KeyEvent.VK_UP)
		{
			player.potentialMove();

			if(map.canMove(new Location(player.getPotentialX(), player.getPotentialY())))
			{
				if(player.getPotentialX() == map.getEnd().getX() && player.getPotentialY() == map.getEnd().getY())
					finished = true;
				player.move();
			}
			if(finished)
				player.move();
			try{
			Thread.sleep(5);
			}catch(Exception ex){}
		}
	}
		repaint();

	}

	public void checkTrap(Graphics g)
	{
		if(player.getR() < map.getWalls().length && player.getC() < map.getWalls()[0].length)
		{
		if(map.getWalls()[player.getR()][player.getC()].getTrap())
		{
			g.setFont(new Font("Monospaced", Font.PLAIN, 18));
			g.drawString("ADDED 20", 120, 120);
			if(!hitTrap)
			player.addTurns(20);
			hitTrap  = true;
		}
		if(!map.getWalls()[player.getR()][player.getC()].getTrap())
			hitTrap = false;
		}
	}

	public void checkTeleport()
	{
		if(player.getR() < map.getWalls().length && player.getC() < map.getWalls()[0].length)
		{
			if(map.getWalls()[player.getR()][player.getC()].isTeleport()&& !teleported)
			{
				teleported = true;
				teleportPoint = map.getWalls()[player.getR()][player.getC()].getLoc();

				for(int i = 0; i < map.getWalls().length; i++)
				{
					for(int j = 0; j < map.getWalls()[0].length; j++)
					{
						if(map.getWalls()[i][j].getLoc() != teleportPoint && map.getWalls()[i][j].isTeleport())
						{
							player.setLocation(new Location(map.getWalls()[i][j].getLoc()));
							break;
						}
					}
				}
			}
			if(!map.getWalls()[player.getR()][player.getC()].isTeleport())
			{
				teleported = false;
			}
		}
	}

	public void checkDeath()
	{
		if(player.getR() < map.getWalls().length && player.getC() < map.getWalls()[0].length)
		{
		if(map.getWalls()[player.getR()][player.getC()].isDeath())

			player.addTurns(200);

		}
	}


	public void keyReleased(KeyEvent e)
	{
			if(!finished)
			{
		if(e.getKeyCode()==KeyEvent.VK_LEFT)
		{

			switch(player.getFacing())
			{
				case 1:
					imgFile = new File("arrowUp.png");
					break;
				case 2:
					imgFile = new File("arrowBack.png");
					break;
				case 3:
					imgFile = new File("arrowDown.png");
					break;
				case 4:
					imgFile = new File("arrow.png");
					break;
			}
			player.turnLeft();
		}
		if(e.getKeyCode()==KeyEvent.VK_RIGHT)
		{

			switch(player.getFacing())
			{
				case 1:
					imgFile = new File("arrowDown.png");
					break;
				case 2:
					imgFile = new File("arrow.png");
					break;
				case 3:
					imgFile = new File("arrowUp.png");
					break;
				case 4:
					imgFile = new File("arrowBack.png");
					break;
			}
			player.turnRight();
		}
	}
		repaint();

	}
	public void keyTyped(KeyEvent e)
	{
	}
	public void mouseClicked(MouseEvent e)
	{
	}
	public void mousePressed(MouseEvent e)
	{
	}
	public void mouseReleased(MouseEvent e)
	{
	}
	public void mouseEntered(MouseEvent e)
	{
	}
	public void mouseExited(MouseEvent e)
	{
	}
	public static void main(String args[])
	{
		MazeProgram app=new MazeProgram();

	}
}
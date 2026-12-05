package solver;

import static solver.InputUtil.LINE_SIZE;
import static solver.InputUtil.SCAN_HEIGHT;
import static solver.InputUtil.SCAN_WIDTH;
import static solver.InputUtil.TILE_SIZE;

import java.awt.AWTException;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Stack;

import javax.imageio.ImageIO;

public final class Bot
{
	public static final int FLAG = -1;
	public static final int EMPTY = 0;
	public static final int HIDDEN = 9;
	
	private Stack<PointBtn> todo = new Stack<>();
	private BufferedImage[][] tileImgArray;
	private int[][] tileArray;
	private Point origin;
	private Robot robot;

	private Bot()
	{
		try {
			robot = new Robot();
		} catch (AWTException e) {
			e.printStackTrace();
		}
		tileImgArray = new BufferedImage[
			SCAN_WIDTH / (TILE_SIZE + LINE_SIZE)][SCAN_HEIGHT / (TILE_SIZE + LINE_SIZE)];
		tileArray = new int[
			SCAN_WIDTH / (TILE_SIZE + LINE_SIZE)][SCAN_HEIGHT / (TILE_SIZE + LINE_SIZE)];
		for(int x = 0; x < tileArray.length; x++)
			for(int y = 0; y < tileArray[0].length; y++)
				tileArray[x][y] = -1;
		@SuppressWarnings("unused")
		UI ui = new UI(this);
	}

	void start(UI ui) throws ScreenNotMaximizedException, IOException, NullPointerException
	{
		ui.setButtonEnabled(false);
		ui.setMessage("");
		readTiles();
		findRipeTiles();
		if(todo.isEmpty())
		{
			cleanUpForRestart(ui);
			return;
		}
//		debugInfo();
		//TODO let user change delay in ui
		zing(250, ui);
	}

	private void readTiles() throws ScreenNotMaximizedException, IOException, FileNotFoundException
	{
		File[] files = new File("resources").listFiles();
		if(files == null) throw new FileNotFoundException();
		BufferedImage[] imgs = new BufferedImage[files.length];
		for(int i = 0; i < files.length; i++)
			imgs[i] = ImageIO.read(files[i]);

		origin = InputUtil.getAlignment(imgs[0], imgs[9]);
		BufferedImage screenSnip = InputUtil.screenshot(origin.x, origin.y);
		for(int x = 0; x < tileImgArray.length; x++)
			for(int y = 0; y < tileImgArray[0].length; y++)
			{
				tileImgArray[x][y] = screenSnip.getSubimage(
					x*(TILE_SIZE + LINE_SIZE), y*(TILE_SIZE + LINE_SIZE), TILE_SIZE, TILE_SIZE);
				for(int i = 0; i < files.length; i++)
				{
					if(InputUtil.isTileEqual(imgs[i], tileImgArray[x][y]))
					{
						tileArray[x][y] = i;
						break;
					}
					//account for colored mouse cursor in screenshot
					//TODO get this color automatically to allow for any cursor
					boolean cursor = tileImgArray[x][y].getRGB(1, 1) == -16755565;
					boolean errorCursor = tileImgArray[x][y].getRGB(1, 1) == -55808;
					if(errorCursor || cursor)
					{
						tileArray[x][y] = 0;
						break;
					}
				}
			}
	}
	
	//TODO bound pair detection, probability density comparison
	private void findRipeTiles()
	{
		for(int x = 1; x < tileArray.length - 1; x++)
			for(int y = 1; y < tileArray[0].length - 1; y++)
				if(tileArray[x][y] >= 1 && tileArray[x][y] <= 8)
				{
					int adjacentHidden = 0;
					int adjacentFlags = 0;
					for(int xi = x - 1; xi <= x + 1; xi++)
						for(int yi = y - 1; yi <= y + 1; yi++)
						{
							if(tileArray[xi][yi] == HIDDEN)
								adjacentHidden++;
							else if(tileArray[xi][yi] == FLAG)
								adjacentFlags++;
						}
					boolean equalFlagsWithHidden =
						adjacentFlags == tileArray[x][y] && adjacentHidden > 0;
					boolean equalSumFlagsHidden = 
						adjacentFlags + adjacentHidden == tileArray[x][y] && adjacentHidden > 0;
					if(equalFlagsWithHidden)
						todo.push(new PointBtn(x, y, InputEvent.BUTTON1_DOWN_MASK)); //safe
					else if(equalSumFlagsHidden)
						todo.push(new PointBtn(x, y, InputEvent.BUTTON3_DOWN_MASK)); //mines
				}
	}
	
	private void zing(int delay, UI ui)
		throws NullPointerException, ScreenNotMaximizedException, IOException
	{
		PointBtn screenTarget = new PointBtn();
		while(!todo.isEmpty())
		{
			PointBtn target = todo.pop();
			if(testMouseMoved(screenTarget))
			{
				cleanUpForRestart(ui);
				return;
			}
			
			screenTarget = new PointBtn(origin.x + target.x*(TILE_SIZE + LINE_SIZE) + TILE_SIZE/2,
										 origin.y + target.y*(TILE_SIZE + LINE_SIZE) + TILE_SIZE/2,
										 target.button);
			click(screenTarget);
			sleep(delay);
		}
		cleanUpForRestart(ui);
		start(ui);
	}
	
	private void click(PointBtn pt)
	{
		robot.mouseMove(pt.x, pt.y);
		robot.mousePress(pt.button);
		robot.mouseRelease(pt.button);
	}

	private boolean testMouseMoved(Point previous)
	{
		if(previous.equals(new Point()))
			return false;
		return !MouseInfo.getPointerInfo().getLocation().equals(previous);
	}
	
	private void sleep(int millis)
	{
		try
		{
			Thread.sleep(millis);
		} catch(InterruptedException e) {}
	}

	void cleanUpForRestart(UI ui)
	{
		while(!todo.isEmpty())
			todo.pop();
		for(int x = 0; x < tileArray.length; x++)
			for(int y = 0; y < tileArray[0].length; y++)
			{
				tileArray[x][y] = -1;
				tileImgArray[x][y] = null;
			}
		origin = null;
		ui.setButtonEnabled(true);
	}
	
	@SuppressWarnings("unused")
	private void debugInfo()
	{
		for(int y = 0; y < tileArray[0].length; y++)
		{
			for(int x = 0; x < tileArray.length; x++)
			{
				String s = "";
				if(todo.contains(new Point(x,y)))
					s += "R";
				s += "" + tileArray[x][y];
				System.out.printf("%3s", s);
			}
			System.out.println();
		}
		System.out.printf("%d ripe tiles", todo.size());
		for(Point p: todo)
			System.out.printf("(%d,%d)", p.x, p.y);
	}

	public static void main(String[] args)
	{
		@SuppressWarnings("unused")
		Bot bot = new Bot();
//		System.out.println(InputUtil.screenshot(0, 0).getRGB(50, 100));
	}
}
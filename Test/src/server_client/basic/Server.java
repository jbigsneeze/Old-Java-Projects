package server_client.basic;

import java.awt.AWTException;
import java.awt.Point;
import java.awt.Robot;
import java.io.IOException;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server
{
	private static Robot rob = null;
	
	static
	{
		try
		{
			rob = new Robot();
		}
		catch (AWTException e)
		{
			e.printStackTrace();
		}
	}
	
	private static Point parse(String s)
	{
		int i = s.indexOf(',');
		int x = Integer.parseInt(s.substring(0, i));
		int y = Integer.parseInt(s.substring(i + 1));
		return new Point(x, y);
	}
	
	private static int getColorAt(Point p)
	{
		return rob.getPixelColor(p.x, p.y).getRGB();
	}
	
	public static void main(String[] args) throws IOException
	{
		ServerSocket serverSocket = new ServerSocket(80);
		Socket socket = serverSocket.accept();
		Scanner fromClient = new Scanner(socket.getInputStream());
		PrintStream printStream = new PrintStream(socket.getOutputStream());
		
		while(true)
		{
			String coords = fromClient.next();
			if(coords.equals("q"))
				break;
			else
			{
				printStream.println(getColorAt(parse(coords)));
			}
		}
		
		printStream.close();
		fromClient.close();
		socket.close();
		serverSocket.close();
	}
}

package server_client.basic;

import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client
{
	public static void main(String[] args) throws UnknownHostException, IOException
	{
		Socket socket = new Socket("127.0.0.1", 80);
		Scanner fromServer = new Scanner(socket.getInputStream());
		PrintStream printStream = new PrintStream(socket.getOutputStream());
		Scanner fromKb = new Scanner(System.in);

		while(true)
		{
			System.out.print("Enter x,y: ");
			String input = fromKb.next();

			printStream.println(input);
			if(input.equals("q"))
				break;
			int color = fromServer.nextInt();
			System.out.println("Color is: " + color);
		}

		fromKb.close();
		printStream.close();
		fromServer.close();
		socket.close();
	}
}

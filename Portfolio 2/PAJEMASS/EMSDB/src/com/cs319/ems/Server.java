package com.cs319.ems;

import java.io.BufferedWriter;
import java.io.IOException;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.List;

public final class Server {
	private static volatile long nextUserID = 0L;
	private static final List<Connection> connectionList = new ArrayList<>();
	private static volatile boolean exit = false;
	private static volatile BufferedWriter writer;
	private static final Server SINGLETON = new Server();
	
	private Server() {
		// To prevent outside instantiation.
	}
	
	public static Server getSingleton() {
		return SINGLETON;
	}
	
	public static void main(String[] args) throws IOException {
		TimeTable.getInstance().save();
		ServerSocket acceptorSocket = new ServerSocket(6667);
		while (!exit) {
			connectionList.add(new Connection(acceptorSocket.accept(), nextUserID++));
			System.out.println("Got connection");
		}
		acceptorSocket.close();
		writer.close();
		while (true) {
			TimeTable.getInstance().shift();
			try {
				Thread.sleep(3600000);
			} catch (InterruptedException e) {
			}
		}
	}

}

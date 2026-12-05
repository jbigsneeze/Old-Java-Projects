package com.cs319.ems;

import java.io.IOException;
import java.net.Socket;
import java.util.NoSuchElementException;
import java.util.Scanner;

public final class Connection implements Runnable {
	private final long id;
	private final Socket socket;
	private volatile boolean connected = true;
	private volatile boolean loggedIn = false;
	
	public boolean isLoggedIn() {
		return loggedIn;
	}
	
	public boolean isConnected() {
		return connected;
	}
	
	public Connection(final Socket socket, final long id) {
		this.socket = socket;
		this.id = id;
		new Thread(this).start();
	}
	
	public void sendMessage(Object object) {
		String string = object.toString();
		byte[] bytes = new byte[string.length()];
		int index = 0;
		for (char c : string.toCharArray()) {
			bytes[index++] = (byte) c;
		}
		try {
			socket.getOutputStream().write(bytes);
			socket.getOutputStream().flush();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public String toString() {
		return socket.getInetAddress().getHostAddress()+":"+id;
	}
	
	@Override
	public void run() {
		Scanner in = null;
		try {
			in = new Scanner(socket.getInputStream());
		} catch (IOException e) {
			e.printStackTrace();
		}
		while (connected) {
			try {
			String output = InputHandler.getInstance().handleInput(in.nextLine());
			if (output != null && output.length() > 0) {
				byte[] bytes = new byte[output.length()];
				int index = 0;
				for (char c : output.toCharArray()) {
					bytes[index++] = (byte) c;
				}
				try {
					socket.getOutputStream().write(bytes);
					socket.getOutputStream().flush();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			} catch (NoSuchElementException e) {
				connected = false;
			}
		}
		in.close();
	}
	
}

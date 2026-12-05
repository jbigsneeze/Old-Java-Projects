package snake.newsnake;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

import snake.newsnake.Snake.Bot;

public final class Main
{
	public static void main(String[] args)
	{
		final Snake snake = new Snake();
		final Bot bot = snake.new Bot();
		
		JFrame frame = new JFrame("Snake");
		frame.add(snake);
		frame.setResizable(false);
		frame.pack();
		frame.setLocation(50, 350);
		frame.setVisible(true);
		frame.addKeyListener(new KeyAdapter()
		{
			@Override
			public void keyPressed(KeyEvent e)
			{
				int code = e.getKeyCode();
				if(code == KeyEvent.VK_ESCAPE) System.exit(0);
				if(code == KeyEvent.VK_P) {new Thread(new Runnable() {
						@Override
						public void run() {
							if(snake.isRunning())
								snake.stop();
							else
								snake.run();
						}
					}).start();}
				if(code == KeyEvent.VK_SPACE) snake.boost(true);
				if(code == KeyEvent.VK_UP) snake.steer(0);
				if(code == KeyEvent.VK_LEFT) snake.steer(1);
				if(code == KeyEvent.VK_DOWN) snake.steer(2);
				if(code == KeyEvent.VK_RIGHT) snake.steer(3);
				if(code == KeyEvent.VK_B) {
					new Thread(new Runnable() {
						@Override
						public void run() {
							if(!bot.isStarted())
								bot.start();
						}
					}).start();
				}
			}
			
			@Override
			public void keyReleased(KeyEvent e)
			{
				int code = e.getKeyCode();
				if(code == KeyEvent.VK_SPACE)
					snake.boost(false);
			}
		});
		frame.addWindowListener(new WindowAdapter() {

		    @Override
		    public void windowClosing(WindowEvent e) {
		        System.exit(0);
		    }
		});
		frame.requestFocus();
	}
}

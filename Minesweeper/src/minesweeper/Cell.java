package minesweeper;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import javax.swing.JButton;

public class Cell extends MouseAdapter implements ActionListener
{
	private JButton button;
	private int row, col;
	private int idCode;
	private BufferedImage image;
	private Minesweeper game;
	private final String flag = "*";
	
	public Cell(int row, int col, Minesweeper game)
	{
		idCode = 0;
		this.row = row;
		this.col = col;
		this.game = game;
		button = new JButton("");
		button.addActionListener(this);
		button.addMouseListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent arg0)
	{
		if(!button.getText().equals(flag))
		{
			game.click(row, col);
		}
	}
	
	@Override
	public void mousePressed(MouseEvent e)
	{
		if(e.getButton() == MouseEvent.BUTTON3)
		{
			if(button.getText().equals(""))
			{
				button.setText(flag);
				game.flag(1);
			}
			else if(button.getText().equals(flag))
			{
				button.setText("");
				game.flag(-1);
			}
			else
			{
				System.out.println("uhhh wrong flag text");
			}
		}
	}
	
	public void show()
	{
		if(!button.getText().equals(flag))
		{
			button.setVisible(false);
		}
	}
	
	public int getIDCode()
	{
		return idCode;
	}

	public void setIDCode(int idCode)
	{
		this.idCode = idCode;
	}
	
	public BufferedImage getImage()
	{
		return image;
	}
	
	public void setImage(BufferedImage image)
	{
		this.image = image;
	}

	public JButton getButton()
	{
		return button;
	}
	
	public int getRow()
	{
		return row;
	}
	
	public int getCol()
	{
		return col;
	}
}
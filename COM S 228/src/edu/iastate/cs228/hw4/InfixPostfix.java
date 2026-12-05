package edu.iastate.cs228.hw4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/**
 * This class evaluates input infix and postfix expressions. 
 *
 * @author Joshua Bicknese
 */
public class InfixPostfix 
{
	/**
	 * Repeatedly evaluates input infix and postfix expressions.  See the project description
	 * for the input description. It constructs a HashMap object for each expression and passes it 
	 * to the created InfixExpression or PostfixExpression object. 
	 *  
	 * @param args
	 * @throws ExpressionFormatException 
	 * @throws UnassignedVariableException 
	 */
	public static void main(String[] args) throws ExpressionFormatException, UnassignedVariableException 
	{
		System.out.println("Evaluation of Infix and Postfix Expressions");
		System.out.println("keys: 1 (standard input) 2 (file input) 3 (exit)");
		System.out.println("(Enter “I” before an infix expression, “P” before a postfix expression)\n");
		Scanner kb = new Scanner(System.in);
		int trial = 0;
		while(true)
		{
			trial++;
			System.out.print("Trial " + trial + ": ");
			int key = kb.nextInt();
			kb.nextLine();
			if(key == 1)
			{
				System.out.print("Expression: ");
				String input = kb.nextLine();
				Expression exp = null;
				if(input.charAt(0) == 'I')
				{
					input = input.substring(2);
					exp = new InfixExpression(input);
					System.out.println("Infix form: " + exp);
					System.out.println("Postfix form: " + ((InfixExpression) exp).postfixString());
				}
				else if(input.charAt(0) == 'P')
				{
					input = input.substring(2);
					exp = new PostfixExpression(input);
					System.out.println("Postfix form: " + exp);
				}
				getUserValues(exp, kb);
				System.out.println("Expression value: " + exp.evaluate() + "\n");
			}
			else if(key == 2)
			{
				System.out.print("Input from a file\nEnter file name: ");
				String fileName = kb.next();
				File file = new File(fileName);
				Scanner reader;
				try
				{
					reader = new Scanner(file);
				}
				catch(FileNotFoundException e)
				{
					System.out.println("Specified file does not exist\n");
					continue;
				}
				System.out.println();
				while(reader.hasNextLine())
				{
					String line = reader.nextLine().trim();
					if(line.length() < 3)// check for blank lines
						continue;
					if(line.charAt(0) == 'I')
					{
						line = line.substring(2);
						InfixExpression ie = new InfixExpression(line);
						System.out.println("Infix form: " + ie);
						System.out.println("Postfix form: " + ie.postfixString());
						getFileValues(ie, reader);
						System.out.println("Expression value: " + ie.evaluate() + "\n");
					}
					else if(line.charAt(0) == 'P')
					{
						line = line.substring(2);
						PostfixExpression pe = new PostfixExpression(line);
						System.out.println("Postfix form: " + pe);
						getFileValues(pe, reader);
						System.out.println("Expression value: " + pe.evaluate() + "\n");
					}
				}
				reader.close();
			}
			else break;
		}
		kb.close();
	}

	/**
	 * Puts variable values from the file into the Expression's HashMap,
	 * if there are non-integer operands in the Expression
	 * 
	 * @param exp the Expression to scan
	 * @param kb the Scanner parsing the file
	 */
	private static void getFileValues(Expression exp, Scanner reader)
	{
		boolean hasAnyVariables = false;
		ArrayList<Character> vars = new ArrayList<>();
		for(char c: exp.toString().toCharArray())
			if(Expression.isVariable(c) && !vars.contains(c))
			{
				hasAnyVariables = true;
				vars.add(c);
			}
		if(hasAnyVariables)
		{
			HashMap<Character, Integer> map = new HashMap<>();
			System.out.println("where");
			for(int i = 0; i < vars.size(); i++)
			{
				String s = reader.nextLine();
				s = Expression.removeExtraSpaces(s);
				s = s.trim();
				//now the line is: letter, space, '=', space, int
				char c = s.charAt(0);
				int n = Integer.parseInt(s.substring(4));
				System.out.println(c + " = " + n);
				map.put(c, n);
			}
			exp.setVarTable(map);
		}
	}
	
	/**
	 * Puts variable values from the user into the Expression's HashMap,
	 * if there are non-integer operands in the Expression
	 * 
	 * @param exp the Expression to scan
	 * @param kb the Scanner parsing keyboard input
	 */
	private static void getUserValues(Expression exp, Scanner kb)
	{
		boolean hasAnyVariables = false;
		ArrayList<Character> vars = new ArrayList<>();
		for(char c: exp.toString().toCharArray())
			if(Expression.isVariable(c))
			{
				hasAnyVariables = true;
				vars.add(c);
			}
		if(hasAnyVariables)
		{
			HashMap<Character, Integer> map = new HashMap<>();
			System.out.println("where");
			for(int i = 0; i < vars.size(); i++)
			{
				System.out.print(vars.get(i) + " = ");
				map.put(vars.get(i), kb.nextInt());
			}
			exp.setVarTable(map);
		}
	}
}
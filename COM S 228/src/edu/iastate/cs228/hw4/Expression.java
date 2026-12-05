package edu.iastate.cs228.hw4;

import java.util.HashMap;

/**
 * @author Joshua Bicknese
 */
public abstract class Expression 
{
	protected String postfixExpression; 		
	protected HashMap<Character, Integer> varTable; // hash map to store variables in the 

	/**
	 * Initialization with a provided hash map. 
	 * 
	 * @param varTbl
	 */
	protected Expression(String st, HashMap<Character, Integer> varTbl)
	{
		postfixExpression = removeExtraSpaces(st);
		setVarTable(varTbl);
	}

	/**
	 * Initialization with a default hash map.
	 * 
	 * @param st
	 */
	protected Expression(String st)
	{
		this(st, new HashMap<Character, Integer>());
	}

	/**
	 * @param varTbl
	 */
	public void setVarTable(HashMap<Character, Integer> varTbl)
	{
		varTable = varTbl;
	}

	/**
	 * Evaluates the infix or postfix expression.
	 *
	 * @return value of the expression 
	 * @throws ExpressionFormatException
	 * @throws UnassignedVariableException
	 */
	public abstract int evaluate() throws ExpressionFormatException, UnassignedVariableException;

	/**
	 * Check if a string represents an integer.  You may call the static method
	 * Integer.parseInt(). 
	 * 
	 * @param s
	 * @return
	 */
	protected static boolean isInt(String s) 
	{
		try
		{
			Integer.parseInt(s);
		}
		catch(NumberFormatException e)
		{
			return false;
		}
		return true; 
	}

	/**
	 * Check if a char represents an operator, i.e., one of '+', '-', '*', '/', '%', '^', '(', ')'. 
	 * 
	 * @param c
	 * @return
	 */
	protected static boolean isOperator(char c)
	{
		return c == '+' || c == '-' || c == '*' || c == '/' || c == '%' || c == '^' || c == '(' || c == ')';
	}

	/** 
	 * Check if a char is a variable, i.e., a lower case English letter. 
	 * 
	 * @param c
	 * @return
	 */
	protected static boolean isVariable(char c) 
	{
		return c >= 97 && c <= 122;
	}

	/**
	 * @param s
	 * @return s without any incidences of more than one consecutive space
	 */
	protected static String removeExtraSpaces(String s)
	{
		return s.replaceAll("\\s+", " ").trim();
	}
}
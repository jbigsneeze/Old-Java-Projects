package edu.iastate.cs228.hw4;

import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * This class evaluates a postfix expression using one stack.    
 *
 * @author Joshua Bicknese
 */
public class PostfixExpression extends Expression 
{
	private int leftOperand;                  // left operand for the current evaluation step             
	private int rightOperand;                 // right operand for the current evaluation step	

	private PureStack<Integer> operandStack = new ArrayBasedStack<>();  // stack of operands

	/**
	 * Constructor stores the input postfix string and initializes the operand stack.
	 * 
	 * @param st  input postfix string. 
	 * @param varTbl  hash map that stores variables from the postfix string and their values.
	 */
	public PostfixExpression(String st, HashMap<Character, Integer> varTbl)
	{
		super(st, varTbl);
	}

	/**
	 * Constructor supplies a default hash map. 
	 * 
	 * @param s
	 */
	public PostfixExpression(String s)
	{
		super(s);
	}

	/**
	 * Outputs the postfix expression according to the format in the project description.
	 * Needs to first call the method toStringHelper() from the class Expression.  
	 */
	@Override 
	public String toString()
	{
		return removeExtraSpaces(postfixExpression); 
	}

	/**
	 * Resets the postfix expression. 
	 * @param st
	 */
	public void resetPostfix(String st)
	{
		postfixExpression = Expression.removeExtraSpaces(st); 
	}

	/**
	 * Scan the postfixExpression and carry out the following:  
	 * 
	 *    1. Whenever an integer is encountered, push it onto operandStack.
	 *    2. Whenever an operator is encountered, invoke it on the two elements popped from
	 *       operandStack, and push the result back onto the stack.  
	 *    3. On encountering a character that is not a digit, an operator, or a blank space, stop 
	 *       the evaluation. 
	 *       
	 * @return value of the postfix expression 
	 * @throws ExpressionFormatException with one of the messages below: 
	 *
	 *           -- "Invalid character" if encountering a character that is not a digit, an operator
	 *              or a whitespace(blank, tab); 
	 *           --	"Too many operands" if operandStack is non-empty at the end of evaluation; 
	 *           -- "Too many operators" if getOperands() throws NoSuchElementException; 
	 *           -- "Divide by zero" if division or modulo is the current operation and rightOperand == 0;
	 *           -- "0^0" if the current operation is "^" and leftOperand == 0 and rightOperand == 0;
	 *           -- self-defined message if the error is not one of the above.
	 *
	 *         UnassignedVariableException if the operand as a variable does not have a value stored
	 *            in the hash map.  In this case, the exception is thrown with the message
	 *            
	 *           -- "Variable <name> was not assigned a value", where <name> is the name of the variable.
	 * @throws UnassignedVariableException 
	 *
	 */
	@Override
	public int evaluate() throws ExpressionFormatException, UnassignedVariableException 
	{
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(postfixExpression);
		while(scanner.hasNext())
		{
			String s = scanner.next();
			
			if(isInt(s))
				operandStack.push(Integer.parseInt(s));
			else if(s.length() == 1 && isVariable(s.charAt(0)))
			{
				char c = s.charAt(0);
				if(varTable.containsKey(c))
					operandStack.push(varTable.get(c));
				else
					throw new UnassignedVariableException("Variable " + c + " was not assigned a value");
			}
			else if(s.length() == 1 && isOperator(s.charAt(0)))
			{
				char c = s.charAt(0);
				try
				{
					getOperands();
				}
				catch(NoSuchElementException e)
				{
					throw new ExpressionFormatException("Too many operators");
				}
				if(rightOperand == 0 && (c == '/' || c == '%'))
					throw new ExpressionFormatException("Divide by zero");
				if(leftOperand == 0 && rightOperand == 0 && c == '^')
					throw new ExpressionFormatException("0^0");
				operandStack.push(compute(c));
			}
			else throw new ExpressionFormatException("Invalid character");
		}
		scanner.close();
		int result = operandStack.pop();
		if(!operandStack.isEmpty())
			throw new ExpressionFormatException("Too many operands");
		return result;
	}

	/** 
	 * Pops the right and left operands from operandStack, and assigns them to rightOperand
	 * and leftOperand, respectively. The stack must have at least two entries.  Otherwise,
	 * throws NoSuchElementException.
	 */
	private void getOperands() throws NoSuchElementException 
	{
		rightOperand = operandStack.pop();
		leftOperand = operandStack.pop();
	}

	/**
	 * Computes "leftOperand op rightOperand". 
	 * 
	 * @param op operator that acts on leftOperand and rightOperand. 
	 * @return
	 */
	private int compute(char op)
	{
		if(op == '+') return leftOperand + rightOperand;
		if(op == '-') return leftOperand - rightOperand;
		if(op == '*') return leftOperand * rightOperand;
		if(op == '/') return leftOperand / rightOperand;
		if(op == '%') return leftOperand % rightOperand;
		if(op == '^') return (int) Math.pow(leftOperand, rightOperand);
		
		System.out.println("PostfixExpression.compute() - This should never happen! " + op);
		return Integer.MIN_VALUE;
	}
}
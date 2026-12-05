package edu.iastate.cs228.hw5;

import java.util.AbstractSet;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/**
 * This class implements a splay tree.  Add any helper methods or implementation details
 * you'd like to include.
 *
 * @author Joshua Bicknese
 */
public class SplayTree<E extends Comparable<? super E>> extends AbstractSet<E>
{
	protected Node root; 
	protected int size; 

	private class Node 
	{
		public E data;
		public Node left;
		public Node parent;
		public Node right;

		public Node(E data, Node parent)
		{
			this.data = data;
			this.parent = parent;
		}

		@Override
		public Node clone()
		{
			return new Node(data, null);
		}
	}
	
	/**
	 * Default constructor constructs an empty tree. 
	 */
	public SplayTree() 
	{
		size = 0;
		root = null;
	}

	/**
	 * Needs to call addBST() later on to complete tree construction. 
	 */
	public SplayTree(E data) 
	{
		this();
		addBST(data);
	}

	/**
	 * Copies over an existing splay tree.  The entire tree structure must be copied.  
	 * No splaying. 
	 * 
	 * @param tree
	 */
	public SplayTree(SplayTree<E> tree)
	{
		this();
		copyRec(tree.root);
	}
	
	private SplayTree(Node root)
	{
		this();
		copyRec(root);
	}
	
	private void copyRec(Node n)
	{
		if(n == null)
			return;
		this.addBST(n.data);
		copyRec(n.left);
		copyRec(n.right);
	}

	/**
	 * This function is here for grading purpose.  It is not a good programming practice.
	 * 
	 * @return root of the splay tree
	 */
	public E getRoot()
	{
		if(root != null)
			return root.data;
		return null;
	}

	@Override 
	public int size()
	{
		return size; 
	}

	/**
	 * Clear the splay tree. 
	 */
	@Override
	public void clear() 
	{
		root = null;
		size = 0;
	}

	// ----------
	// BST method
	// ----------

	/**
	 * Adds an element to the tree without splaying.  The method carries out a binary search tree
	 * addition.  It is used for initializing a splay tree. 
	 * 
	 * @param data
	 * @return true if addition takes place  
	 *         false otherwise 
	 */
	public boolean addBST(E data)
	{
		if(root == null)
		{
			root = new Node(data, null);
			++size;
			return true;
		}
		Node current = root;
		while(true)
		{
			int comp = current.data.compareTo(data);
			if(comp == 0)
				return false;
			else if(comp > 0)
			{
				if(current.left != null)
					current = current.left;
				else
				{
					current.left = new Node(data, current);
					++size;
					return true;
				}
			}
			else
			{
				if(current.right != null)
					current = current.right;
				else
				{
					current.right = new Node(data, current);
					++size;
					return true;
				}
			}
		}
	}

	// ------------------
	// Splay tree methods 
	// ------------------

	/**
	 * Inserts an element into the splay tree.  In case the element was not contained, this  
	 * creates a new node and splays the tree at the new node. If the element exists in the 
	 * tree already, it splays at the node containing the element. 
	 * 
	 * @param  data  element to be inserted
	 * @return true  if addition takes place 
	 *         false otherwise(i.e., data is in the tree already)
	 */
	@Override 
	public boolean add(E data)
	{
		if(!addBST(data))
		{
			splay(data);
			return false;
		}
		splay(data);
		return true; 
	}

	/**
	 * Determines whether the tree contains an element.  Splays at the node that stores the 
	 * element.  If the element is not found, splays at the last node on the search path.
	 * 
	 * @param  data  element to be determined whether to exist in the tree
	 * @return true  if the element is contained in the tree 
	 *         false otherwise
	 */
	public boolean contains(E data)
	{
		if(data == null)
			return false;
		Node n = findEntry(data);
		splay(n);
		if(n.data.compareTo(data) == 0)
			return true;
		return false;
	}

	/**
	 * Splays at a node containing data.  Exists for coding convenience, code readability, and
	 * testing purpose.
	 * 
	 * @param data
	 */
	public void splay(E data) 
	{
		contains(data);
	}

	/**
	 * Removes the node that stores an element.  Splays at its parent node after removal
	 *(No splay if the removed node was the root.) If the node was not found, the last node 
	 * encountered on the search path is splayed to the root.
	 * 
	 * @param  data  element to be removed from the tree
	 * @return true  if the object is removed 
	 *         false if it was not contained in the tree 
	 */
	public boolean remove(E data)
	{
		Node n = findEntry(data);
		boolean found = n.data.compareTo(data) == 0;
		if(found)
		{
			if(isLeftChild(n))
			{
				Node joined;
				if(n.left == null && n.right == null)
					n.parent.left = null;
				else if(n.left == null && n.right != null)
				{
					n.parent.left = n.right;
					n.right.parent = n.parent;
				}
				else
				{
					joined = join(n.left, n.right);
					n.parent.left = joined;
					joined.parent = n.parent;
				}
				size--;
			}
			else if(isRightChild(n))
			{
				Node joined;
				if(n.left == null && n.right == null)
					n.parent.right = null;
				else if(n.left == null && n.right != null)
				{
					n.parent.right = n.right;
					n.right.parent = n.parent;
				}
				else
				{
					joined = join(n.left, n.right);
					n.parent.right = joined;
					joined.parent = n.parent;
				}
				size--;
			}
			else if(n == root)
			{
				if(size == 1)
				{
					root = null;
					size = 0;
				}
				else if(size == 2)
				{
					if(root.left != null)
						root = root.left;
					else//root.right != null
						root = root.right;
					root.parent = null;
					size = 1;
				}
				else
				{
					root = join(n.left, n.right);
					size--;
				}
			}
			else
			{
				System.out.println("remove: this should never happen");
				return false;
			}
		}
		if(n != root)
			splay(n.parent);
		
		return found;
	}

	/**
	 * This method finds an element stored in the splay tree that is equal to data as decided 
	 * by the compareTo() method of the class E.  This is useful for retrieving the value of 
	 * a pair <key, value> stored at some node knowing the key, via a call with a pair 
	 * <key, ?> where ? can be any object of E.   
	 * 
	 * Splays at the node containing the element or the last node on the search path. 
	 * 
	 * @param  data
	 * @return element such that element.compareTo(data) == 0
	 */
	public E findElement(E data) 
	{
		Node n = findEntry(data);
		splay(n);
		if(data.compareTo(n.data) == 0)
			return n.data;
		return null;
	}

	/**
	 * Finds the node that stores an element.  It is called by several methods including contains(), 
	 * add(), remove(), and findElement(). 
	 * 
	 * No splay at the found node. 
	 *
	 * @param  data  element to be searched for 
	 * @return node  if found or the last node on the search path otherwise
	 *         null  if size == 0. 
	 */
	protected Node findEntry(E data)
	{
		if(size == 0)
			return null;
		Node prev = null;
		Node current = root;
		while(current != null)
		{
			int comp = current.data.compareTo(data);
			if(comp == 0)
			{
				return current;
			}
			else if(comp > 0)
			{
				prev = current;
				current = current.left;
			}
			else
			{
				prev = current;
				current = current.right;
			}
		}
		return prev;
	}

	/** 
	 * Join the two subtrees T1 and T2 rooted at root1 and root2 into one.  It is 
	 * called by remove(). 
	 * 
	 * Precondition: All elements in T1 are less than those in T2. 
	 * 
	 * Access the largest element in T1, and splay at the node to make it the root of T1.  
	 * Make T2 the right subtree of T1.  The method is called by remove(). 
	 * 
	 * @param root1  root of the subtree T1 
	 * @param root2  root of the subtree T2 
	 * @return the root of the joined subtree
	 */
	protected Node join(Node root1, Node root2)
	{
		SplayTree<E> leftJoint = new SplayTree<>(root1);
		Iterator<E> iter = leftJoint.iterator();
		E largest = null;
		while(iter.hasNext())
			largest = iter.next();
		leftJoint.splay(largest);
		if(leftJoint.root != null)	
			leftJoint.root.right = root2;
		if(root2 != null)
			root2.parent = leftJoint.root;
		return leftJoint.root;
	}

	/**
	 * Splay at the current node.  This consists of a sequence of zig, zigZig, or zigZag 
	 * operations until the current node is moved to the root of the tree.
	 * 
	 * @param current  node to splay
	 */
	protected void splay(Node current)
	{
		if(current == null || current == root)
			return;
		Node h = current;
		int height = 0;
		while(h != root && h != null)
		{
			height++;
			h = h.parent;
		}
		while(height > 0)
		{
			if(height >= 2)
			{
				if(isLeftChild(current) == isLeftChild(current.parent))
					zigZig(current);
				else
					zigZag(current);
				height -= 2;
			}
			else
			{
				zig(current);
				height--;
			}
		}
	}
	
	private boolean isLeftChild(Node n)
	{
		if(n == root)
			return false;
		return n.parent.left == n;
	}
	
	private boolean isRightChild(Node n)
	{
		if(n == root)
			return false;
		return n.parent.right == n;
	}

	/**
	 * This method performs the zig operation on a node. Calls leftRotate() 
	 * or rightRotate().
	 * 
	 * @param current node to perform the zig operation on
	 */
	protected void zig(Node current)
	{
		if(current == root)
			return;
		if(isLeftChild(current))
			rightRotate(current);
		else if(isRightChild(current))
			leftRotate(current);
		else
			System.out.println("zig: this should never happen");
	}

	/**
	 * This method performs the zig-zig operation on a node. Calls leftRotate() 
	 * or rightRotate().
	 * 
	 * @param current node to perform the zig-zig operation on
	 */
	protected void zigZig(Node current)
	{
		if(current == root)
			return;
		if(current.parent == root)
		{
			System.out.println("can't zigZig; going to zig instead");
			zig(current);
			return;
		}
		if(isLeftChild(current))
		{
			rightRotate(current.parent);
			rightRotate(current);
		}
		else if(isRightChild(current))
		{
			leftRotate(current.parent);
			leftRotate(current);
		}
		else
			System.out.println("zigZig: this should never happen");
	}

	/**
	 * This method performs the zig-zag operation on a node. Calls leftRotate() 
	 * or rightRotate() or both.
	 * 
	 * @param current node to perform the zig-zag operation on
	 */
	protected void zigZag(Node current)
	{
		if(current == root)
			return;
		if(current.parent == root)
		{
			System.out.println("can't zigZag; going to zig instead");
			zig(current);
			return;
		}
		if(isLeftChild(current))
		{
			rightRotate(current);
			leftRotate(current);
		}
		else if(isRightChild(current))
		{
			leftRotate(current);
			rightRotate(current);
		}
		else
			System.out.println("zigZag: this should never happen");
	}

	/**
	 * Carries out a left rotation at a node such that after the rotation 
	 * its former parent becomes its left child. 
	 * 
	 * @param current
	 */
	private void leftRotate(Node current)
	{
		if(current == root)
		{
			System.out.println("leftRotate: current is the root");
			return;
		}
		boolean clear = false;
		if(current.left != null)
		{
			current.parent.right = current.left;
			current.left.parent = current.parent;
		}
		else
			clear = true;
		current.left = current.parent;
		if(clear)
			current.left.right = null;
		if(current.parent == root)
		{
			root = current;
			current.parent = null;
		}
		else
		{
			if(current.parent.parent.data.compareTo(current.data) < 0)
				current.parent.parent.right = current;
			else if(current.parent.parent.data.compareTo(current.data) > 0)
				current.parent.parent.left = current;
			else
				System.out.println("leftRotate: this should never happen!");
			current.parent = current.parent.parent;
		}
		current.left.parent = current;
	}

	/**
	 * Carries out a right rotation at a node such that after the rotation 
	 * its former parent becomes its right child. 
	 * 
	 * @param current
	 */
	private void rightRotate(Node current)
	{	
		if(current == root)
		{
			System.out.println("rightRotate: current is the root");
			return;
		}
		boolean clear = false;
		if(current.right != null)
		{
			current.parent.left = current.right;
			current.right.parent = current.parent;
		}
		else
			clear = true;
		current.right = current.parent;
		if(clear)
		{
			current.right.left = null;
		}
		if(current.parent == root)
		{
			root = current;
			current.parent = null;
		}
		else
		{
			if(current.parent.parent.data.compareTo(current.data) > 0)
				current.parent.parent.left = current;
			else if(current.parent.parent.data.compareTo(current.data) < 0)
				current.parent.parent.right = current;
			else
				System.out.println("rightRotate: this should never happen!");
			current.parent = current.parent.parent;
		}
		current.right.parent = current;
	}

	@Override
	public Iterator<E> iterator()
	{
		return new SplayTreeIterator();
	}

	/**
	 * Write the splay tree according to the format specified in Section 2.2 of the project 
	 * description.
	 * 	
	 * Calls toStringRec(). 
	 *
	 */
	@Override 
	public String toString()
	{
		StringBuilder sb = new StringBuilder();
		toStringRec(root, sb, 0);
		return sb.toString();
	}

	private void toStringRec(Node n, StringBuilder sb, int depth)
	{
		if(n != null)
		{
			if(n.left != null && n.left.parent != n)
				throw new IllegalStateException("n's left child's parent is not n");
			if(n.right != null && n.right.parent != n)
				throw new IllegalStateException("n's right child's parent is not n");
		}
		for(int i = 0; i < depth; ++i)
			sb.append("    ");
		if(n == null)
		{
			sb.append("null\n");
			return;
		}
		sb.append(n.data.toString());
		sb.append("\n");
		if(n.left != null || n.right != null)
		{
			toStringRec(n.left, sb, depth + 1);   
			toStringRec(n.right, sb, depth + 1);
		}
	}

	/**
	 * Iterator implementation for this splay tree.  The elements are returned in 
	 * ascending order according to their natural ordering.  All iterator methods 
	 * are exactly the same as those for a binary search tree--no splaying at 
	 * any node as the cursor moves.
	 */
	private class SplayTreeIterator implements Iterator<E>
	{
		private Deque<Node> stack = new LinkedList<>();
		Node pending; 

		public SplayTreeIterator()
		{
			Node current = root;
			while(current != null)
			{
				stack.push(current);
				current = current.left;
			}
		}

		@Override
		public boolean hasNext()
		{
			return !stack.isEmpty();
		}

		@Override
		public E next()
		{
			if(!hasNext())
				throw new NoSuchElementException();
			pending = stack.pop();
			Node current = pending.right;
			while(current != null)
			{
				stack.push(current);
				current = current.left;
			}
			return pending.data;
		}

		@Override
		public void remove()
		{
			if(pending == null)
				throw new IllegalStateException();
			if(pending.left != null && pending.right != null)
			{
				if(pending.parent == null)
				{
					stack.clear();
					stack.push(pending);
				}
				else
				{
					Node rightChild = pending.right;
					while(stack.pop()!= rightChild) 
					{
						System.out.print("");
					}
					stack.push(pending);
				}
			}
			unlinkNode(pending);
			pending = null;
		}

		private void unlinkNode(Node n)
		{
			if(n.left != null && n.right != null)
			{
				Node s = successor(n);
				n.data = s.data;
				n = s;
			}

			Node replacement = null;    
			if(n.left != null)
			{
				replacement = n.left;
			}
			else if(n.right != null)
			{
				replacement = n.right;
			}

			if(n.parent == null)
			{
				root = replacement;
			}
			else
			{
				if(n == n.parent.left)
				{
					n.parent.left = replacement;
				}
				else
				{
					n.parent.right = replacement;
				}
			}

			if(replacement != null)
			{
				replacement.parent = n.parent;
			}
			--size;
		}

		private Node successor(Node n)
		{
			if(n == null)
				return null;
			else if(n.right != null)
			{
				Node current = n.right;
				while(current.left != null)
				{
					current = current.left;
				}
				return current;
			}
			else 
			{
				Node current = n.parent;
				Node child = n;
				while(current != null && current.right == child)
				{
					child = current;
					current = current.parent;
				}
				return current;
			}
		}
	}
}
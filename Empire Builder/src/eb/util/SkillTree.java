package eb.util;

public final class SkillTree<E>
{
	private Node root;
	private boolean visitFlag = false;

	/*FIXME private*/ class Node
	{
		public E data;
		public Node[] parents;
		public Node[] children;
		public boolean visited = false;

		public Node(E data, Node[] parents, Node[] children)
		{
			this.data = data;
			this.parents = parents;
			this.children = children;
		}
		
		@Override
		public String toString()
		{
			return data.toString();
		}
	}

	SkillTree(E data)
	{
		root = new Node(data, null, null);
	}

	void add(E data, E father, E mother)
	{
		visitFlag = !visitFlag;
	}
	
	private Node containsNode(E query, Node n)
	{
		System.out.println(n.toString());
		n.visited = visitFlag;
		
		if(n.data.equals(query))
			return n;
		
//		if(n.son != null && (n.son.visited != visitFlag))
//			containsNode(query, n.son);
//		if(n.daughter != null && (n.daughter.visited != visitFlag))
//			containsNode(query, n.daughter);
		
		return null;
	}

	public static void main(String[] args)
	{

	}

}
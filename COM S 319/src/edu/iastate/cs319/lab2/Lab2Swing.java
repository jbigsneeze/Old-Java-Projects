package edu.iastate.cs319.lab2;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;

public class Lab2Swing extends JFrame {
	private static final long serialVersionUID = -5266031159446641606L;
	JTabbedPane tabbedPane = new JTabbedPane(SwingConstants.BOTTOM);
	
	public Lab2Swing() throws IOException {
		setupListTab();
		setupTreeTab();
		setupTableTab();
		getContentPane().add(tabbedPane, BorderLayout.CENTER);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(new Dimension(400, 400));
		setLocationRelativeTo(null);
	}
	
	private void setupListTab() throws IOException {
		final DataModel listModel = new DataModel("companies.txt");
		JList<String> list = new JList<>(listModel);
		
		JScrollPane scrollPane = new JScrollPane(list);
		JPanel listButtonPanel = new JPanel();
		JPanel scrollPanePanel = new JPanel();
		scrollPanePanel.setLayout(new BorderLayout());
		scrollPanePanel.add(scrollPane);
		JButton addButton = new JButton("Add");
		addButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String newCompany = JOptionPane.showInputDialog(null, "What is the new company?", "Enter new company name", JOptionPane.QUESTION_MESSAGE);
				try {
					if(newCompany != null)
						listModel.add(newCompany);
				} catch (IOException e1) {
					e1.printStackTrace();
				}
				list.repaint();
				scrollPane.repaint();
			}
			
		});
		JButton removeButton = new JButton("Remove");
		removeButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					listModel.remove(list.getSelectedIndex());
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			}
			
		});
		listButtonPanel.add(addButton);
		listButtonPanel.add(removeButton);
		scrollPanePanel.add(listButtonPanel, BorderLayout.SOUTH);
		tabbedPane.addTab("List", null, scrollPanePanel, null);
	}
	
	private void setupTreeTab() {
		DefaultMutableTreeNode mammals = new DefaultMutableTreeNode("Mammals");
		mammals.add(new DefaultMutableTreeNode("Human"));
		mammals.add(new DefaultMutableTreeNode("Kangaroo"));
		mammals.add(new DefaultMutableTreeNode("Elephant"));
		mammals.add(new DefaultMutableTreeNode("Goat"));
		DefaultMutableTreeNode reptiles = new DefaultMutableTreeNode("Reptiles");
		reptiles.add(new DefaultMutableTreeNode("Lizard"));
		reptiles.add(new DefaultMutableTreeNode("Boa"));
		reptiles.add(new DefaultMutableTreeNode("Iguana"));
		DefaultMutableTreeNode birds = new DefaultMutableTreeNode("Birds");
		birds.add(new DefaultMutableTreeNode("Duck"));
		birds.add(new DefaultMutableTreeNode("Pigeon"));
		birds.add(new DefaultMutableTreeNode("Turkey"));
		birds.add(new DefaultMutableTreeNode("Goose"));
		DefaultMutableTreeNode insects = new DefaultMutableTreeNode("Insects");
		insects.add(new DefaultMutableTreeNode("Termite"));
		insects.add(new DefaultMutableTreeNode("Ladybug"));
		insects.add(new DefaultMutableTreeNode("Fly"));
		insects.add(new DefaultMutableTreeNode("Ant"));
		DefaultMutableTreeNode fish = new DefaultMutableTreeNode("Fish");
		fish.add(new DefaultMutableTreeNode("Sword Fish"));
		fish.add(new DefaultMutableTreeNode("Shark"));
		fish.add(new DefaultMutableTreeNode("Eel"));
		DefaultMutableTreeNode root = new DefaultMutableTreeNode("Animals");
		root.add(mammals);
		root.add(reptiles);
		root.add(birds);
		root.add(insects);
		root.add(fish);
		DefaultTreeModel model = new DefaultTreeModel(root);
		JTree tree = new JTree(model);
		tree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
		JScrollPane scrollpane = new JScrollPane(tree);
		
		JButton treeAddButton = new JButton("Add");
		treeAddButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String newAnimal = JOptionPane.showInputDialog(null, "What is the new animal?",
					"Enter new animal name", JOptionPane.QUESTION_MESSAGE);
		        TreePath currentSelection = tree.getSelectionPath();
				if(currentSelection != null)
				{
					DefaultMutableTreeNode currentNode = (DefaultMutableTreeNode)
						(currentSelection.getLastPathComponent());
					if(currentNode.isLeaf() && currentNode != tree.getModel().getRoot()) {
						((DefaultMutableTreeNode) currentNode.getParent()).add(
							new DefaultMutableTreeNode(newAnimal));
						((DefaultTreeModel) tree.getModel()).reload(currentNode.getParent());
					}
					else {
						currentNode.add(new DefaultMutableTreeNode(newAnimal));
						((DefaultTreeModel) tree.getModel()).reload(currentNode);
					}
				}
				else {
					tree.setModel(new DefaultTreeModel(new DefaultMutableTreeNode(newAnimal)));
				}
			}
		});
		JButton treeRemoveButton = new JButton("Remove");
		treeRemoveButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
		        TreePath currentSelection = tree.getSelectionPath();
		        if(currentSelection != null) {
		            DefaultMutableTreeNode currentNode = (DefaultMutableTreeNode)
		                         (currentSelection.getLastPathComponent());
		            DefaultMutableTreeNode parent = (DefaultMutableTreeNode)(currentNode.getParent());
		            if (parent != null) {
		            	((DefaultTreeModel) tree.getModel()).removeNodeFromParent(currentNode);
		            }
		            else if(currentNode == tree.getModel().getRoot()) {
		            	tree.setModel(new DefaultTreeModel(null));
		            }
		            ((DefaultTreeModel) tree.getModel()).reload(currentNode.getParent());
		        }
	            scrollpane.repaint();
	            tree.repaint();
			}
		});
		JPanel treeButtonPanel = new JPanel();
		treeButtonPanel.add(treeAddButton);
		treeButtonPanel.add(treeRemoveButton);
		
		JPanel treePanel = new JPanel();
		treePanel.setLayout(new BorderLayout());
		treePanel.add(scrollpane);
		treePanel.add(treeButtonPanel, BorderLayout.SOUTH);
		
		tabbedPane.addTab("Tree", null, treePanel, null);
	}
	
	private void setupTableTab() {
		JTable table = new JTable();
		tabbedPane.addTab("Table", null, table, null);
	}
	
	public static void main(String[] args) throws IOException {
		Lab2Swing swing = new Lab2Swing();
		swing.setVisible(true);
	}
}
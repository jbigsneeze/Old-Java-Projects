package edu.iastate.cs319.lab2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractListModel;

public class DataModel extends AbstractListModel<String> {
	private static final long serialVersionUID = 3387915002478218189L;
	private final List<String> list = new ArrayList<>();
	private final String filePath;

	//I chose to throw the exception instead of catching it here because the invoking class should handle this issue.
	public DataModel(final String filePath) throws IOException {
		this.filePath = filePath;
		BufferedReader reader = new BufferedReader(new FileReader(filePath));
		String line;
		while((line = reader.readLine()) != null) {
			list.add(line);
		}
		reader.close();
	}

	private void saveList() throws IOException {
		fireContentsChanged(this, 0, getSize());
		BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
		for(String company : list) {
			writer.write(company);
			writer.newLine();
		}
		writer.close();
	}

	public void add(String newCompany) throws IOException {
		list.add(newCompany);
		saveList();
	}

	public void remove(int index) throws IOException {
		if(index < 0 || index >= list.size()) {
			return;
		}
		list.remove(index);
		saveList();
	}

	@Override
	public int getSize() {
		return list.size();
	}

	@Override
	public String getElementAt(int index) {
		return list.get(index);
	}
	
	//for debugging
	List getList() {
		return list;
	}
}
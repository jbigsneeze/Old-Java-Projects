package com.cs319.ems;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Set;

public final class Day implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6557225143605959290L;
	private final Date date;
	private final HashMap<String, Shift> shifts = new HashMap<>();
	
	public Day(Date date) {
		this.date = date;
	}
	
	public Set<String> getWorkingEmployees() {
		return shifts.keySet();
	}
	
	public final void printSchedule() {
		for (String emp : shifts.keySet()) {
			Shift shift = shifts.get(emp);
			System.out.println(emp+": "+shift.getStart()+", "+shift.getEnd());
		}
	}
	
	public final Date getDate() {
		return date;
	}
	
	public final void schedule(String employee, Shift shift) {
		shifts.put(employee, shift);
	}
	
	public final boolean worksToday(String employee) {
		return shifts.containsKey(employee);
	}
	
	public final Shift getShift(String employee) {
		return shifts.get(employee);
	}
	
	public final boolean swapShifts(String oldEmployee, String newEmployee) {
		if (worksToday(newEmployee) || !worksToday(oldEmployee)) {
			return false;
		}
		Shift shift = shifts.get(oldEmployee);
		shifts.remove(oldEmployee, shift);
		shifts.put(newEmployee, shift);
		return true;
	}
}

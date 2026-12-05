package com.cs319.ems;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Calendar;

public final class TimeTable {
	private static final TimeTable INSTANCE = new TimeTable();
	private Week[] weeks = new Week[2];
	
	public static TimeTable getInstance() {
		return INSTANCE;
	}
	
	public void schedule(String[] employees) {
		for (Week week : weeks) {
			week.schedule(employees);
		}
		save();
	}
	
	public String getEmployeeSchedule(String employee) {
		String schedule = "";
		for (Week week : weeks) {
			schedule += week.getWeekString(employee);
		}
		return schedule;
	}
	
	public String getEmployeeShift(int month, int day, String employee) {
		Calendar calendar = Calendar.getInstance();
		for (Week week : weeks) {
			calendar.setTime(week.getDay(Week.MONDAY).getDate());
			if (calendar.get(Calendar.MONTH) == month && calendar.get(Calendar.DAY_OF_MONTH) <= day && day - calendar.get(Calendar.DAY_OF_MONTH) < 7) {
				return week.getDay(day).getShift(employee).toString();
			}
		}
		return "";
	}
	
	private TimeTable() {
		File timeTable = new File("./timetable.ser");
		if (timeTable.exists()) {
			try {
				ObjectInputStream input = new ObjectInputStream(new FileInputStream(timeTable));
				weeks = (Week[]) input.readObject();
				input.close();
			} catch (IOException | ClassNotFoundException e) {
				e.printStackTrace();
			}
		} else {
			Calendar calendar = Calendar.getInstance();
			while (calendar.get(Calendar.DAY_OF_WEEK) != Calendar.MONDAY) {
				calendar.add(Calendar.HOUR_OF_DAY, -24);
			}
			for (int i = 0; i < weeks.length; i++) {
				weeks[i] = new Week(calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
				calendar.add(Calendar.HOUR_OF_DAY, 168);
			}
		}
	}
	
	public final void printWeeks() {
		for (Week week : weeks) {
			week.printWeek();
		}
	}
	
	public final void shift() {
		Calendar calendar = Calendar.getInstance();
		// Can only shift on monday (first day) of week 2 (weeks[1])
		if (!weeks[1].getDay(Week.TUESDAY).getDate().after(calendar.getTime()) || !calendar.getTime().after(weeks[0].getDay(Week.SUNDAY).getDate())) {
			return;
		}
		weeks[0].copy(weeks[1]);
		weeks[1] = new Week(calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
		save();
	}
	
	public final void save() {
		try {
			ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(new File("./timetable.ser")));
			out.writeObject(weeks);
			out.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

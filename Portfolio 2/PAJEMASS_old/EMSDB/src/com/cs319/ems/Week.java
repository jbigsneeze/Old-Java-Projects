package com.cs319.ems;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public final class Week implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -1082638771848742701L;
	
	//Day indexes.
	public static final int MONDAY = 0;
	public static final int TUESDAY = 1;
	public static final int WEDNESDAY = 2;
	public static final int THURSDAY = 3;
	public static final int FRIDAY = 4;
	public static final int SATURDAY = 5;
	public static final int SUNDAY = 6;
	
	private final Day[] days = new Day[7];
	
	public Week(final int month, final int monday) {
		Calendar thisWeek = Calendar.getInstance();
		thisWeek.set(Calendar.getInstance().get(Calendar.YEAR), month, monday, 0, 0, 0);
		for (int i = 0; i < 7; i++) {
			days[i] = new Day(thisWeek.getTime());
			thisWeek.add(Calendar.HOUR_OF_DAY, 24);
		}
	}
	
	public String[] getNotAlreadyWorking(String[] employees) {
		List<String> emps = new ArrayList<String>();
		outer : for (String employee : employees) {
			for (Day day : days) {
				if (day.worksToday(employee)) {
					continue outer;
				}
			}
			emps.add(employee);
		}
		return emps.toArray(new String[emps.size()]);
	}
	
	public List<String> getWorkingEmployees() {
		List<String> emps = new ArrayList<String>();
		for (Day day : days) {
			for (String emp : day.getWorkingEmployees()) {
				if (emps.contains(emp))
					continue;
				emps.add(emp);
			}
		}
		return emps;
	}
	
	public int getHours(String employee) {
		int hours = 0;
		for (Day day : days) {
			if (day.worksToday(employee)) {
				hours += day.getShift(employee).getHours();
			}
		}
		return hours;
	}
	
	public String getWeekString(String employee) {
		String ret = "";
		for (Day day : days) {
			if (day.worksToday(employee)) {
				Calendar calendar = Calendar.getInstance();
				calendar.setTime(day.getShift(employee).getStart());
				ret += calendar.get(Calendar.MONTH)+":"+calendar.get(Calendar.DAY_OF_MONTH)+",";
			}
		}
		return ret;
	}
	
	public String getDayString(int day, String employee) {
		return days[day].getShift(employee).toString();
	}
	
	public String[] shuffle(String[] stringArray) {
		String[] newArray = new String[stringArray.length];
		List<String> stringList = new ArrayList<>(stringArray.length);
		for (String string : stringArray) {
			stringList.add(string);
		}
		int index = 0;
		while (stringList.size() > 0) {
			newArray[index++] = stringList.remove((int) (Math.random() * (stringList.size() - 1)));
		}
		return newArray;
	}
	
	public void schedule(String[] employees) {
		employees = shuffle(getNotAlreadyWorking(employees));
		if (employees.length == 0) {
			return;
		}
		int employee = 0;
		int day = 0;
		int start = 8;
		int end = 17;
		int[] times = new int[employees.length];
		for (int i = 0; i < times.length; i++) {
			times[i] = 0;
		}
		boolean done = false;
		outer : while (!done) {
			while (days[day].worksToday(employees[employee])) {
				employee++;
				employee %= employees.length;
			}
			if (40 - times[employee] > 9) {
				days[day].schedule(employees[employee], getShift(day, start, end));
				times[employee] += 9;
			} else if (times[employee] < 40) {
				int time = 40 - times[employee];
				if (time > 0)
					days[day].schedule(employees[employee], getShift(day, start + time / 2, (end - time / 2) + (time % 2)));
				times[employee] = 40;
			}
			employee++;
			day++;
			day %= days.length;
			employee %= employees.length;
			for (String emp : employees) {
				if (getHours(emp) < 40) {
					continue outer;
				}
			}
			done = true;
		}
	}
	
	public final void printWeek() {
		for (String emp : getWorkingEmployees()) {
			System.out.println(emp+"'s total hours: "+getHours(emp));
		}
		for (Day day : days) {
			System.out.println(day.getDate());
			day.printSchedule();
		}
	}
	
	private final Shift getShift(int day, int start, int end) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(days[day].getDate());
		calendar.add(Calendar.HOUR_OF_DAY, start);
		Date startTime = calendar.getTime();
		calendar.add(Calendar.HOUR_OF_DAY, end-start);
		Date endTime = calendar.getTime();
		return new Shift(startTime, endTime);
	}
	
	public final void copy(Week otherWeek) {
		System.arraycopy(otherWeek.days, 0, days, 0, 7);
	}
	
	public final Day getDay(final int day) {
		return days[day];
	}
}

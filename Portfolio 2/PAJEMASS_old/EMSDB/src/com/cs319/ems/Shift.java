package com.cs319.ems;

import java.util.Date;

public final class Shift {
	private final Date start;
	private final Date end;
	private final int hours;
	
	public Shift(final Date start, final Date end) {
		this.start = start;
		this.end = end;
		hours = (int) (end.getTime() - start.getTime()) / 3600000;
	}
	
	public final Date getStart() {
		return start;
	}
	
	public final Date getEnd() {
		return end;
	}
	
	public final int getHours() {
		return hours;
	}
	
	@Override
	public String toString() {
		return (start.getTime() / 1000)+","+(end.getTime() / 1000);
	}
}

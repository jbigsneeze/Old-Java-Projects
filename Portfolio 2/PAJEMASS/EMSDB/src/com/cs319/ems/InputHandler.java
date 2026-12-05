package com.cs319.ems;

public final class InputHandler {

	private static final InputHandler INSTANCE = new InputHandler();

	public static final InputHandler getInstance() {
		return INSTANCE;
	}

	private InputHandler() {

	}

	public final String handleInput(final String input) {
		System.out.println("Got input: " + input);
		try {
			String keyword = input.substring(0, input.indexOf(" "));
			switch (keyword.toUpperCase()) {
			case "TEST":
				System.out.println("Test...");
				break;
			case "SCHEDULE":
				String[] employees = input.replace(keyword + " ", "").split(",");
				TimeTable.getInstance().schedule(employees);
				break;
			case "GET":
				String employeeUsername = input.replace(keyword + " ", "");
				return TimeTable.getInstance().getEmployeeSchedule(employeeUsername);
			case "GET_SHIFT": // GET_SHIFT month day employee
				String[] tokens = input.split(" ");
				int month = Integer.parseInt(tokens[1]);
				int day = Integer.parseInt(tokens[2]);
				return TimeTable.getInstance().getEmployeeShift(month, day, tokens[3]);
			default:
				System.out.println("No case for keyword: " + keyword);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
}

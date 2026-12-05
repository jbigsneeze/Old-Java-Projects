<?php
session_start();

interface iEmployee {

}

class Employee {
	private final $firstName;
	private final $middleInitial;
	private final $lastName;
	private final $sex;
	private final $dob;
	private final $employeeType;
	private final $email;
	private final $phoneNumber;
	private final $address;
	private final $city;
	private final $state;
	private final $zip;

	public function __construct($firstName, $middleInitial, $lastName, $sex, $dob, $employeeType, $email, $phoneNumber, $address, $city, $state, $zip) {
		self::$firstName = $firstName;
		self::$middleInitial = $middleInitial;
		self::$lastName = $lastName;
		self::$sex = $sex;
		self::$dob = $dob;
		self::$employeeType = $employeeType;
		self::$email = $email;
		self::$phoneNumber = $phoneNumber;
		self::$address = $address;
		self::$city = $city;
		self::$state = $state;
		self::$zip = $zip;
	}

	public function getFirstName() {
		return $firstName;
	}

	public function getMiddleInitial() {
		return $middleInitital;
	}

	public function getLastName() {
		return $lastName;
	}
	
	public function getSex() {
		return $sex;
	}
	
	public function getDOB() {
		return $dob;
	}

	public function getEmployeeType() {
		return $employeeType;
	}

	public function getEmail() {
		return $email;
	}

	public function getPhoneNumber() {
		return $phoneNumber;
	}

	public function getAddress() {
		return $address;
	}

	public function getCity() {
		return $city;
	}

	public function getState() {
		return $state;
	}

	public function getZip() {
		return $zip;
	}
}
?>
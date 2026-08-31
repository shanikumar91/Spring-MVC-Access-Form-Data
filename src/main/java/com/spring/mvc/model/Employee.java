package com.spring.mvc.model;

public class Employee {
		private String name;
		private String department;
		private int age;
		
		public Employee() {
			System.out.println("Employee default constructor");
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getName() {
			return name;
		}
		public void setDepartment(String department) {
			this.department = department;
		}
		public String getDepartment() {
			return department;
		}
		public void setAge(int age) {
			this.age = age;
		}
		public int getAge() {
			return age;
		}

}

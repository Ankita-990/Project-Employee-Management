package org.company.assign;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.company.constant.Constant;
import org.company.employee.Employee;

public class AddEmployees {
	
	private static final String[] DESIGNATIONS = {
			"Backend Developer",
			"Frontend Developer",
			"Software Tester",
			"Data Analyst",
			"DB Admin",
	};
	
	public static List<Employee> generateEmployees(int count){
		List<Employee> employees = new ArrayList<Employee>();
		Random rand = new Random();
		
		for(int i=0; i<count; i++) {
			String designation = DESIGNATIONS[rand.nextInt(DESIGNATIONS.length)];
			Boolean available = rand.nextDouble() > 0.1;			// 90% employees are available
			Integer totalWorkHour = rand.nextInt(15);				
			employees.add(new Employee((i+1), designation, available, totalWorkHour));
		}
		return employees;
	}
	
	public static Double calculateOverTime(Employee employee) {
		Double salary;
		if(employee.getTotalWorkHour() > Constant.MAX_WORKING_HOUR) {
			employee.setIsOvertime(true);
			Integer overtime = employee.getTotalWorkHour() - Constant.MAX_WORKING_HOUR;
			employee.setOvertimeHours(overtime);
			salary = Constant.COST_PER_HOUR + (Constant.OVERTIME_COST_UNIT_PER_HOUR * employee.getOvertimeHours());
			employee.setTotalSalary(salary);
		}
		else {
			employee.setIsOvertime(false);
			salary = Double.valueOf(Constant.COST_PER_HOUR * Constant.MAX_WORKING_HOUR);
			employee.setTotalSalary(salary);
		}
		
		
		return employee.getTotalSalary();
	}

}

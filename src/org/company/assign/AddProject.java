package org.company.assign;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.company.constant.Constant;
import org.company.employee.Employee;
import org.company.project.Project;

public class AddProject {
	
	public static List<Project> generateProjects(int count, List<Employee> employee){
		List<Project> projects = new ArrayList<Project>();
		Random rand = new Random();
		Calendar cal = Calendar.getInstance();
		cal.set(2025,  Calendar.JANUARY, 1); 		// start from 2025
		
		for(int i=0; i<count; i++) {
			cal.add(Calendar.DAY_OF_YEAR, rand.nextInt(365));
			Date startDate = cal.getTime();
			int durationHours = 4 + rand.nextInt(9);
			cal.add(Calendar.HOUR, durationHours);
			Date endDate = cal.getTime();
			
			projects.add(new Project((i+1), startDate, endDate));
		}
		return projects;
	}
	
	
	
	public static Employee[] selectProjectTeam(List<Employee> employees) {
		Random rand = new Random();
		
		List<Employee> availableEmployees = employees.stream()
				.filter(e -> e.getAvailable())
				.collect(Collectors.toList());
		
		Set<String> usedDesginations = new HashSet<>();
		List<Employee> team = new ArrayList<Employee>();
		
//		add employees if team size is less than EMPLOYEE_PER_PROJECT
		while(team.size() < Constant.EMPLOYEE_PER_PROJECT) {
			Employee emp = availableEmployees.get(rand.nextInt(availableEmployees.size()));
			
//			check whether the employee with same designation is present or not
			if(!usedDesginations.contains(emp.getDesignation())) {
				team.add(emp);
				usedDesginations.add(emp.getDesignation());
				availableEmployees.remove(emp);
			}
		}
		
		return team.toArray(new Employee[0]);
		
	}
	
	public static long hoursBetween(Date start, Date end) {
		return (end.getTime() - start.getTime()) / (1000 * 60 * 60);	// convert milliseconds to hours
	}
}










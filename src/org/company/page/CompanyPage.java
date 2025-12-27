package org.company.page;

import java.text.SimpleDateFormat;
import java.util.List;

import org.company.assign.AddEmployees;
import org.company.assign.AddProject;
import org.company.employee.Employee;
import org.company.project.Project;

public class CompanyPage {
	
	public static void main(String[] args) {
		
//		EMPLOYEE
		List<Employee> employees = AddEmployees.generateEmployees(100);
		
//		Add overtime hours based on Total Working Hour
		for(Employee emp: employees) {
			AddEmployees.calculateOverTime(emp);
		}
		
		 // Print first 10 for verification
		System.out.println("********** EMPLOYEE DETAILS **********");
        employees.subList(0, Math.min(10, employees.size())).forEach(emp ->{
        	System.out.println("Employee ID: " + emp.getEid());
        	System.out.println("Designation: " + emp.getDesignation());
        	System.out.println("Available: " + emp.getAvailable());
        	System.out.println("Total Work Hour: " + emp.getTotalWorkHour());
        	System.out.println("Overtime: " + emp.getIsOvertime());
        	System.out.println("Cost per Hour: " + emp.getTotalSalary());
        	System.out.println();
        });
        
//        Employees available 
		long availableCount = employees.stream()
								.filter(emp -> emp.getAvailable()).count();
		System.out.println("Availables: " + availableCount);
		
		
		
//		PROJECT
		List<Project> projects = AddProject.generateProjects(100, null);
		
		for(Project project: projects) {
			Employee[] team = AddProject.selectProjectTeam(employees);
			project.setEmployee(team);
			
		}
		
		System.out.println();
		
		// Print first 5 projects for verification
		System.out.println("********** PROJECT DETAILS **********");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        projects.subList(0, Math.min(5, projects.size())).forEach(p -> {
            System.out.println(p);
            System.out.println("Team size: " + p.getEmployee().length);
            System.out.println("Duration: " + 
            		AddProject.hoursBetween(p.getStartDate(), p.getEndDate()) + " hours\n");
        });
		
        System.out.println("Availables: " + availableCount);
		
	}

}

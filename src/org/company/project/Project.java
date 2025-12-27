package org.company.project;

import java.util.Date;

import org.company.employee.Employee;

public class Project {
	
	Integer pid;
	String projectName;
	Date startDate;
	Date endDate;
	Employee[] employee;
	
	public Project() {
		super();
	}
	
	public Project(Integer pid, Date startDate, Date endDate) {
		super();
		this.pid = pid;
		this.startDate = startDate;
		this.endDate = endDate;
	}
	
	
	public Employee[] getEmployee() {
		return employee;
	}
	public void setEmployee(Employee[] employee) {
		this.employee = employee;
	}
	public Integer getPid() {
		return pid;
	}
	public void setPid(Integer pid) {
		this.pid = pid;
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public Date getStartDate() {
		return startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	public Date getEndDate() {
		return endDate;
	}
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

}

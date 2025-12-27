package org.company.employee;

public class Employee {
	
	private Integer eid;
	private String designation;
	private Boolean available;
	private Integer totalWorkHour;
	private Boolean isOvertime;
	private Double totalSalary;
	private Integer overtimeHours;
	
	
	public Employee() {
		super();
	}
	
	public Employee(Integer eid, String designation, Boolean available, Integer totalWorkHour) {
		super();
		this.eid = eid;
		this.designation = designation;
		this.available = available;
		this.totalWorkHour = totalWorkHour;
	}
	
	public Employee(Double totalSalary) {
		this.totalSalary = totalSalary;
	}
	
	public Integer getTotalWorkHour() {
		return totalWorkHour;
	}
	public void setTotalWorkHour(Integer totalWorkHour) {
		this.totalWorkHour = totalWorkHour;
	}
	public Double getTotalSalary() {
		return totalSalary;
	}

	public void setTotalSalary(Double totalSalary) {
		this.totalSalary = totalSalary;
	}
	public Integer getEid() {
		return eid;
	}
	public void setEid(Integer eid) {
		this.eid = eid;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public Boolean getAvailable() {
		return available;
	}
	public void setAvailable(Boolean available) {
		this.available = available;
	}
	public Boolean getIsOvertime() {
		return isOvertime;
	}
	public Integer getOvertimeHours() {
		return overtimeHours;
	}
	public void setOvertimeHours(Integer overtimeHours) {
		this.overtimeHours = overtimeHours;
	}

	public void setIsOvertime(Boolean isOvertime) {
		this.isOvertime = isOvertime;
	}
	
	
}

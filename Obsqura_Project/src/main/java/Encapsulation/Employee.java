package Encapsulation;

public class Employee {
	private double Salary=34000;
	private String Name;
	//setter
	//public void setSalary(double Salary)
	//{
		//this.Salary=Salary;
	//}
	public void setName(String Name)
	{
		this.Name=Name;
	}
	public double getSalary()
	{
		return Salary;
	}
	public String getName()
	{
		return Name;
	}
}

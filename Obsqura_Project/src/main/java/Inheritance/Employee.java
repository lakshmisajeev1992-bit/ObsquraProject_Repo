package Inheritance;

public class Employee {
	String Name="Lakshmi";
	float Salary=50000;
	float bonus=5000;
	float deduction;
	float leave=3;
	void calculateDeduction() {
	
	if(leave>2)
	{
		deduction=(Salary-(leave*500));
		System.out.println("After leave Deduction is:"+deduction);
		
	}
	}
	void displayDetails() {
	System.out.println("Employee name:"+Name);
	System.out.println("Total salary:"+Salary);
	System.out.println("Bonus:"+bonus);
	System.out.println("Total leave:"+leave);
}

}
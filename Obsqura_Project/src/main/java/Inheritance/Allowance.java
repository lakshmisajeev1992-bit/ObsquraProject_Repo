package Inheritance;

public class Allowance extends Employee {

		float hra=0.05f*Salary;
		float pf=0.2f*Salary;
		float DA=0.1f*Salary;
		float AfterDeduction;
		

		void DisplayAllowance(float Salary)
		{
			System.out.println("HRA:"+hra);
			System.out.println("PF:"+pf);
			System.out.println("DA:"+DA);
			AfterDeduction=Salary+bonus+hra-pf-DA;
			System.out.println("Take home is:"+AfterDeduction);
		}


}

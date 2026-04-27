package Encapsulation;

public class EmployeeMain {

	public static void main(String[] args) {
		Employee em1=new Employee();
		//em1.setSalary(35000.0);
		em1.setName("Lakshmi");
		System.out.println(em1.getName());
		System.out.println(em1.getSalary());

	}

}

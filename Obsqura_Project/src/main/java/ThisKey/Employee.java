package ThisKey;

public class Employee {
	static String college="Anna University";
	String Name;
	int ID;
	Employee(String Name,int ID)
	{
		this.Name=Name;
		this.ID=ID;
		
	}
	void display()
	{
		
		System.out.println("Emp Name"+Name);
		System.out.println("Emp ID"+ID);
		System.out.println("College:"+college);
	}

}

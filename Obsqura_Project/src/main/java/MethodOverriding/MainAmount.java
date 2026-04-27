package MethodOverriding;

public class MainAmount {

	public static void main(String[] args) {
		OffSeason os=new OffSeason();
		os.discount();
		OffSeason on=new OnSeason();
		on.discount();
		

	}

}

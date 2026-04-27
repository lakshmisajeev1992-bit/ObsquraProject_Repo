package Inheritance;

public class MultiMain {

	public static void main(String[] args) {
		Bmw b=new Bmw();//grand child acess all the above classes 
		b.newFeature();
		b.horn();
		b.Start();
		b.Stop();
		Tata t=new Tata();//access only tata and car class
		t.horn();
		t.Start();
		t.Stop();
	
		
}

}

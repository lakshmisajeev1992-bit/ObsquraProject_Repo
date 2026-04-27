package Set;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {

	public static void main(String[] args) {
		Set <String> s=new HashSet<>();
		s.add("java");
		s.add("python");
		s.add("java");//duplicate not allowed
		s.add("javascript");
		System.out.println(s);
		
			

	}

}

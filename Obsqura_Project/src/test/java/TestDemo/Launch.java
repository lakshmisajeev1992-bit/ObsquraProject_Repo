package TestDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launch {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();//launch url
				driver.get("http://localhost:5173/signin");//open url
				//to check title of the page
				String title =driver.getTitle();//tittle of the page
				if(title.equals("keedriver-admin"))
				{
					System.out.println("Test passed");
				}
				else
				{
					System.out.println("Test Failed");
				}
			
				//driver.close();
	}

}

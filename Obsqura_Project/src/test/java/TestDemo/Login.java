package TestDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login {
	
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();//launch url
		driver.get("http://localhost:5173/signin");//open url
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		
	
		WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		username.sendKeys("karthi");
		WebElement password=driver.findElement(By.id("password"));
		password.sendKeys("1234");
		WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
		loginBtn.click();
		String enteredUser = driver.findElement(By.id("username")).getAttribute("value");
		if (enteredUser.equals("karthi")) {
		    System.out.println("Test Passed: Username entered: " + enteredUser);
		} else {
		    System.out.println("Test Failed");
		}
		
		
	   
	    
		
	}


}

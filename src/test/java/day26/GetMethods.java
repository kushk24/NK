package day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {

	WebDriver driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	System.out.println(driver.getTitle());
	//System.out.println(driver.getCurrentUrl());
	//System.out.println(driver.getPageSource());	
		
	String windowid=driver.getWindowHandle();	
	System.out.println("Window ID:"+windowid);	
	
	Thread.sleep(5000);
		
	driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
	Set<String> windowids=driver.getWindowHandles();
	System.out.println(windowids);
		
		
		
		
		
	}

}

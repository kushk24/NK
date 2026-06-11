package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {

	WebDriver driver = new ChromeDriver();
	//Thread.sleep(5000);

	driver.get("https://demo.nopcommerce.com/register");
	driver.manage().window().maximize();
		
	//WebElement logo=driver.findElement(By.xpath("//img[alt='nopCommerce demo store']"));
		
	//System.out.println("Display status of logo:"+logo.isDisplayed());
	
	//isEnabled
	//boolean status=driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
	//System.out.println("Enable status:"+status);
		

	WebElement male_rd=driver.findElement(By.xpath("//input[@id='gender-male']"));	
	WebElement female_rd=driver.findElement(By.xpath("//input[@id='gender-female']"));	
	
	System.out.println("Before selection......");
	System.out.println(male_rd.isSelected());
	System.out.println(female_rd.isSelected());
	
	System.out.println("After selecting male......");
	male_rd.click();
	System.out.println(male_rd.isSelected());
	System.out.println(female_rd.isSelected());
	
	System.out.println("After selecting female......");
	female_rd.click();
	System.out.println(male_rd.isSelected());
	System.out.println(female_rd.isSelected());
	
	boolean newsletterstatus=driver.findElement(By.xpath("//input[@id='NewsLetterSubscriptions_0__IsActive']")).isSelected();
	System.out.println("News letter checkbox staus:"+newsletterstatus);
	
		
	}

}

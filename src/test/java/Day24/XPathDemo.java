package Day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("//input[@placeholder='Search']']")).sendKeys("T-shirt");
		
		//driver.findElement(By.xpath("//input[@name='search'][@placeholder='Search]")).sendKeys("T-shirt");

		//driver.findElement(By.xpath("//input[@name='search' and @placeholder='Search]")).sendKeys("T-shirt");

		//driver.findElement(By.xpath("//input[@name='search' or @placeholder='Search]")).sendKeys("T-shirt");

		//driver.findElement(By.xpath("//*[text()='MacBook']")).click();
		
		//boolean displaystatus = driver.findElement(By.xpath("//h3[text()='Featured']")).isDisplayed();
		//System.out.println(displaystatus);

		//String value = driver.findElement(By.xpath("//h3[text()='Featured']")).getText();
		//System.out.println(value);
		
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Sea')]")).sendKeys("Honey");
		
		driver.findElement(By.xpath("//input[starts-with(@placeholder,'Sea')]")).sendKeys("Honey");
		
		//Chained xpath
		boolean status=driver.findElement(By.xpath("//div[@id='logo']/a/img")).isDisplayed();
        System.out.println(status);
		
	} 

}

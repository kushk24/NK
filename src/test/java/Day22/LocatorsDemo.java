package Day22;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoblaze.com/");
		
		driver.manage().window().maximize();
		
		//driver.findElement(By.name("search")).sendKeys("Mac");
		
		boolean logoDisplaysStatus=driver.findElement(By.id("nava")).isDisplayed();
		System.out.println(logoDisplaysStatus);
		
		//driver.findElement(By.linkText("Tablets")).click();
		
		//driver.findElement(By.partialLinkText("Tab")).click();

		List<WebElement> headerLinks=driver.findElements(By.className("list-inline-item"));
		System.out.println("total number of header links:"+headerLinks.size());
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("total no of links:"+links.size());
		
		
		List<WebElement> images=driver.findElements(By.tagName("img"));
		System.out.println("total no of images:"+images.size());
		
		
		
		
		
		
	}

}

package day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocators {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//tag id  tag#id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-Shirt");
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-Shirt");

		
		//tag class   tag.classname
		
	    //driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Tablet");
	
		// tag attribute  tag[attribute='value']
		//driver.findElement(By.cssSelector("input[name='q']")).sendKeys("Ram");
		
		//tag class attribute
		
		driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("Mannu");
	}

}

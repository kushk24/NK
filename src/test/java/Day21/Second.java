package Day21;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Second {

	public static void main(String[] args) {
		
        WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();

		driver.get("https://www.agilent.com/en");
		
		//driver.findElement(By.id("firstName")).sendKeys("Krish");
		
		//driver.findElement(By.className("form-check-input")).click();
		
		//driver.findElement(By.linkText());
		
		//driver.findElement(By.className("agilentchat-innerbox")).click();

		driver.findElement(By.tagName("MegaMenu-Services")).click();
	}

}

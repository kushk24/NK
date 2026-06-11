package day29;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckboxs {

	public static void main(String[] args) {
    
		WebDriver driver=new ChromeDriver();
		driver.get("testautamationpratice.blogspot.com");
		driver.manage().window().maximize();
		
		//1.select specfic checkbox
		//driver.findElement(By.xpath(By.xpath("//input[@id='sunday']")).click();
		
		//2.select all the checkboxes
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='from-check-input' and @type='checkbox']"));
		
		/*for(int i=0;i<checkboxes.size();i++)
			(
				checkboxes.get(i).click();	
					)	
	}*/
		/*for(WebElement checkbox:checkboxes)
		{
			checkbox.click();
		}*/
		
		//3) Select last 3 checkbox

        //total no of checkbox-how many checkbox want to select=starting index
		//7-4=4
		for (int i=4;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
			
		}

}}

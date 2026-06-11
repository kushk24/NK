package day30;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handleframes {

	public static void main(String[] args) {

	 WebDriver driver=new ChromeDriver();	
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	 driver.get("https://ui.vision/demo/webtest/frames/");	
	 driver.manage().window().maximize();
	 
	 //Frame 1
	 WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
	 driver.switchTo().frame(frame1); // passed frame as a webelement  //switch to frame1
	 driver.findElement(By.xpath("//input[@name='mytext']")).sendKeys("Welcome");
	 
	 driver.switchTo().defaultContent();// go back the page 
	 
	 //Frame2
	 WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html'"));
	 driver.switchTo().frame(frame2);
	 
	 driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Selenium");
	 
	 driver.switchTo().defaultContent();  // go back to page
	 
	 // Frame3
	 WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
	 driver.switchTo().frame(frame3);
	 
	 driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Java");
	 
	 //inner iframe - part of frame 3     
	 
	 
	}

}

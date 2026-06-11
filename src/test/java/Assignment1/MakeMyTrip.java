package Assignment1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MakeMyTrip {

	public static void main(String[] args) throws InterruptedException {
      
		 WebDriver driver=new ChromeDriver();	
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		 driver.get("https://www.easemytrip.com/");
		 driver.manage().window().maximize();

		 Thread.sleep(3000);
		 
		 driver.findElement(By.xpath("//button[@id='eva_closeBtn']")).click();

		 driver.findElement(By.xpath("//span[normalize-space()='Login or Signup']")).click();
		 driver.findElement(By.xpath("//span[normalize-space()='Customer Login']")).click();
		 
		 driver.findElement(By.xpath("//input[@id='txtEmail']")).sendKeys("krishvpt216@gmail.com");
		 driver.findElement(By.xpath("//input[@id='shwotp']")).click();
		 //driver.findElement(By.id("otp")).sendKeys("123456");
		 //driver.findElement(By.xpath("//input[@id='txtOTP0']")).sendKeys("091335");
		 driver.findElement(By.xpath("(//input[@id='txtEmail2'])[1]")).sendKeys("Kuh@3229");
		 //driver.findElement(By.xpath("//input[@ng-click='PasswordLogin()']")).click();

		 driver.findElement(By.name("btn_Login")).click();

		 driver.findElement(By.xpath("//span[normalize-space()='Hotels']")).click();
		 driver.findElement(By.xpath("//div[@id='divCheckInid']//div[@class='tripdtlarea']")).click();
		 driver.findElement(By.xpath("//span[@id='snd_3_10/06/2026']")).click();
		 driver.findElement(By.xpath("//div[@id='btnDoneCallX']")).click();
		 driver.findElement(By.xpath("//span[@id='spnCheckoutDate']")).click();
		 driver.findElement(By.xpath("//span[@id='trd_3_17/06/2026']")).click();
		 driver.findElement(By.xpath("//div[@id='btnDoneCallX']")).click();
		 driver.findElement(By.xpath("//button[@id='btnSearch']")).click(); 
		 
		 
		 
		 
		 
		 
		 
		 
		 


         		
		
		
	}

}

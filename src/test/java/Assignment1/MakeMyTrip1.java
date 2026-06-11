package Assignment1;

import javax.xml.datatype.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MakeMyTrip1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.easemytrip.com/");
		driver.manage().window().maximize();

		Thread.sleep(3000);

		// Close popup
		driver.findElement(By.id("eva_closeBtn")).click();

		// Login
		driver.findElement(By.xpath("//span[text()='Login or Signup']")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[text()='Customer Login']")).click();

		// Email
		driver.findElement(By.id("txtEmail")).sendKeys("krishvpt216@gmail.com");
		 driver.findElement(By.xpath("//input[@id='shwotp']")).click();


		// Password
		 driver.findElement(By.xpath("(//input[@id='txtEmail2'])[1]")).sendKeys("Kuh@3229");

		// Login
		driver.findElement(By.name("btn_Login")).click();

		Thread.sleep(5000);

		// Hotels
		driver.findElement(By.xpath("//span[text()='Hotels']")).click();

		Thread.sleep(2000);

		// Check-in
		driver.findElement(By.id("divCheckInid")).click();

		Thread.sleep(2000);

		// Select check-in date
		driver.findElement(By.xpath("//span[@id='snd_3_10/06/2026']")).click();

		driver.findElement(By.id("btnDoneCallX")).click();

		Thread.sleep(2000);

		// Check-out
		driver.findElement(By.id("spnCheckoutDate")).click();

		Thread.sleep(2000);

		// Select checkout date
		driver.findElement(By.xpath("//span[@id='trd_3_17/06/2026']")).click();

		driver.findElement(By.id("btnDoneCallX")).click();

		// Search
		driver.findElement(By.id("btnSearch")).click();
		
	}

}

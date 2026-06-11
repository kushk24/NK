package Day21;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://stgwww.agilent.com/");
    
		String act_title = driver.getTitle();
  
		if (act_title.equals("Agilent Technologies | Agilent")) {
			System.out.println("test passed_");
		}

		else {
			System.out.println("test failed");
		
		}
		
		driver.close();

	}

}

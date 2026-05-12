package POPs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Calender {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.redbus.in/");
		driver.findElement(By.xpath("//div[@ role='combobox']")).click();
		Thread.sleep(3000);
		
//	print the today date Exactly 
		
	/*	WebElement date=driver.findElement(By.xpath("//div[@class='searchWidget___f80f9f ']//div[@aria-selected='true']/span"));
	 *	System.out.println("Today date : "+date.getText());
	 *	
	 *	
	 * driver.findElement(By.xpath("//div[@ role='combobox']")).click();
	 */	
		
		
//  value stored in the variable month 
		
		String month = "April";
		WebElement date1=driver.findElement(By.xpath("//p[contains(text(),'"+month+"')]/ancestor::div[@class='searchWidget___f80f9f ']"
				+ "//div[@aria-selected='true']/span"));
		
		System.out.println("Today date : "+date1.getText());
		
		date1.click();
		driver.quit();

	}

}

package UsingWebDriverUtilites;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class UsingRelativePath {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver= new EdgeDriver();
		
		// maximize the window
		driver.manage().window().maximize();

//		naviagate to an appln
		driver.get("file:///C:/Users/LENOVO/Desktop/Selenuim.html");
		Thread.sleep(3000); 
//		identify the user name  tf and pass the text in it
		
		driver.findElement(By.xpath("//input[1]")).sendKeys("Bhaskara");
		Thread.sleep(3000);
		
//		identify the password tf and pass the text in it
		driver.findElement(By.xpath("//input[2]")).sendKeys("1234556778999");
		Thread.sleep(3000);

//		identify login btn and click on it
//		wutil.driver.findElement(By.xpath("html/body/button[1]")).click();
//		Thread.sleep(3000);

//		click on forgot password
		driver.findElement(By.xpath("//a")).click();
		Thread.sleep(3000);
//		close the browser
		driver.quit();
	}


}



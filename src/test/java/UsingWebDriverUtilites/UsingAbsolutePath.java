package UsingWebDriverUtilites;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import GenericUtilities.WebDriverUtilites;

public class UsingAbsolutePath {

	public static void main(String[] args) throws InterruptedException {
		WebDriverUtilites wutil = new WebDriverUtilites();

		// launch the browser
		wutil.launchTheBrowser();
		// maximize the window
		wutil.maximizeMethod();

//		naviagate to an appln
		wutil.getMethod("file:///C:/Users/LENOVO/Desktop/Selenuim.html");
		Thread.sleep(3000);
//		identify the user name  tf and pass the text in it
		WebElement un = wutil.driver.findElement(By.xpath("html/body/input[1]"));
		un.sendKeys("Bhaskara");
		Thread.sleep(3000);

//		identify the password tf and pass the text in it
		WebElement pswd = wutil.driver.findElement(By.xpath("html/body/input[2]"));
		pswd.sendKeys("1234556778999");
		Thread.sleep(3000);

//		identify login btn and click on it
		wutil.driver.findElement(By.xpath("html/body/button[1]")).click();
		Thread.sleep(3000);

//		click on forgot password
		wutil.driver.findElement(By.xpath("html/body/a")).click();
		Thread.sleep(3000);
//		close the browser
		wutil.quitMethod();
	}

}

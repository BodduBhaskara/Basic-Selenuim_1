package FaceBook;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import POM_FB.FBLoginPage;

public class LoginPage {

	public static void main(String[] args) throws InterruptedException {
//		launchBrowser
		WebDriver driver = new EdgeDriver();
//		maximumize
		driver.manage().window().maximize();
//	navigate to an application	
		driver.get("https://www.facebook.com/");
//		identify text field and pass the text Field
//		WebElement emailTF=driver.findElement(By.name("email"));
//				emailTF.sendKeys("Selenuim");
//				
//				refresh the page
//		driver.navigate().refresh();
//		Thread.sleep(3000);
//		identify text field and pass the text Field
//
//		emailTF.sendKeys("Java");

//		for this StaleElementReferenceExeption
//		
//		identify text field and pass the text Field

		FBLoginPage fb = new FBLoginPage(driver);

		fb.getEmailTf().sendKeys("selenuim");
		Thread.sleep(3000);

//		refresh the page
		driver.navigate().refresh();

//		identify text field and pass the text Field
		fb.getEmailTf().sendKeys("java");
		Thread.sleep(3000);

//		 close the browser
		driver.quit();
//		

	}

}

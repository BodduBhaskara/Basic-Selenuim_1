package Syncgronizatoin;

import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import GenericUtilities.WebDriverUtilites;
import POM_FB.FBLoginPage;

public class ExampleForPom {

	public static void main(String[] args) throws InterruptedException {
//		launch the browser
		WebDriverUtilites wtil = new WebDriverUtilites();

		wtil.launchTheBrowser();
//		implicity wait
		wtil.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		wtil.maximizeMethod();

//	navigate to an applicaton	
		wtil.getMethod("https://www.facebook.com/");

//	Explicity wait	
		WebDriverWait wait = new WebDriverWait(wtil.driver, Duration.ofSeconds(20));

//		POm of FaceBook
		FBLoginPage fb = new FBLoginPage(wtil.driver);

//	header	
		String header = wtil.getTitleMethod();

		wait.until(ExpectedConditions.titleContains(header));

		System.out.println(header);

//	pass the login field	
		WebElement ele = fb.getEmailTf();

//		verfication example
		if (fb.getEmailTf().isDisplayed()) {
			wait.until(ExpectedConditions.visibilityOf(ele)).sendKeys("123");
			System.out.println("java is entered in the Email text field");
		} else {
			System.out.println("Eamil text field is not dispalyed");
		}

//	getters example
		Dimension size = fb.getEmailTf().getSize();

		System.out.println(size);

//	pass the pwd field	
		WebElement ele2 = fb.getPswdTf();
		wait.until(ExpectedConditions.visibilityOf(ele2)).sendKeys("@123");

//	click the login button	is verification and action method

		if (fb.getLoginbtn().isEnabled()) {

			wait.until(ExpectedConditions.elementToBeClickable(fb.getLoginbtn())).click();
			System.out.println("Button is enabled and Clicked ");
		} else {
			System.out.println("button is not enabled");
		}

		Thread.sleep(3000);

		wtil.quitMethod();

	}

}

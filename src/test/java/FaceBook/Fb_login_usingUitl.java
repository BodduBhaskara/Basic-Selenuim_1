package FaceBook;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import GenericUtilities.WebDriverUtilites;
import POM_FB.FB_login;

public class Fb_login_usingUitl {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverUtilites wutil=new WebDriverUtilites();
//		launch the browser
		
		wutil.launchTheBrowser();
//		maimize the browser
		wutil.maximizeMethod();
//		navigate to an application
		wutil.getMethod("https://www.facebook.com/");
		Thread.sleep(3000);
//		pass the TEXT field by using pom
		FB_login fb=new FB_login(wutil.driver);
		
		fb.login("java", "123");
		Thread.sleep(3000);
//		get title
		System.out.println(wutil.getTitleMethod());
		
		
		wutil.quitMethod();
		
	}

}

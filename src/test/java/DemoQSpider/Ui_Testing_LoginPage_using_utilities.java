package DemoQSpider;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.module.Browser;

import GenericUtilities.WebDriverUtilites;
import POMUtilities.QSpiders_Demo;

public class Ui_Testing_LoginPage_using_utilities {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriverUtilites util =new WebDriverUtilites();
		
//		launch the browser
		util.launchTheBrowser();
//		Maximize the browser
		util.maximizeMethod();
//		launch the application
		util.getMethod("https://demoapps.qspiders.com/");
		
		QSpiders_Demo q =new QSpiders_Demo(util.driver);
		
		q.getUITesting().click();
		Thread.sleep(3000);
//		identify text field and pass the text Field

		q.getLoginName().sendKeys("java");
		q.getPassword().sendKeys("12345");
		q.getEmailId().sendKeys("qsprder@123");
		
		Thread.sleep(3000);
		
//		close the browser
		util.quitMethod();
	}

}

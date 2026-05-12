package DemoQSpider;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import POMUtilities.QSpiders_Demo;

public class Ui_Testing_LoginPage {

	public static void main(String[] args) throws InterruptedException {
//		launch the browser
		WebDriver driver=new EdgeDriver();
//		Maximize the browser
		driver.manage().window().maximize();
		
//		Navigate to an application
		driver.get("https://demoapps.qspiders.com/");
		
		QSpiders_Demo q= new QSpiders_Demo(driver);
		
		q.getUITesting().click();
		Thread.sleep(3000);
//		identify text field and pass the text Field

		q.getLoginName().sendKeys("java");
		q.getPassword().sendKeys("12345");
		q.getEmailId().sendKeys("qsprder@123");
		
		Thread.sleep(3000);
//		close the browser
		driver.quit();
		
	}

}

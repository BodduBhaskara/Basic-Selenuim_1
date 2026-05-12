package DemoQSpider;

import GenericUtilities.WebDriverUtilites;
import POMUtilities.QSpiders_Demo1;

public class Ui_Testing_LoginPage_using_utilities1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverUtilites util =new WebDriverUtilites();
//		launch the browser
		util.launchTheBrowser();
//		launch the browser

		util.maximizeMethod();
//		navigate to an application

		util.getMethod("https://demoapps.qspiders.com/");
		Thread.sleep(4000);
		
//		pass the TEXT field by using pom

		QSpiders_Demo1 q=new QSpiders_Demo1(util.driver);
		
		q.getUITesting();
		Thread.sleep(4000);
		
		q.login("java", "123@gmail", "123456");
		
		Thread.sleep(3000);
		
		util.quitMethod();
		

	}

}

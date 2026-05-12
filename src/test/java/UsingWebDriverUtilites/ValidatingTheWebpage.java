package UsingWebDriverUtilites;

import GenericUtilities.WebDriverUtilites;

public class ValidatingTheWebpage {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverUtilites wutil=new WebDriverUtilites();
		
//  launch the browser
		wutil.launchTheBrowser();
		
//		Maximum the window
		wutil.maximizeMethod();
		
//		navigate to an appln
		wutil.getMethod("https://www.facebook.com/");
		Thread.sleep(3000);
		
//		validating the webpage
		String acturl = wutil.getCurrentUrlMethod();
		String expurl = "facebook";
		
		if(acturl.contains(expurl)) {
			System.out.println("Test pass");
		}else {
			System.out.println("Test Fail");
		}
		
//		close the browser
		wutil.quitMethod();
	}

}

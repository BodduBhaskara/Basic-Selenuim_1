package POM_FB;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FB_login {

	
//		declartion
		
		@FindBy(xpath="//input[@name='email']")
		
		private WebElement UserName;
		
		
		@FindBy(xpath="//input[@name='pass']")
		
		private WebElement pwrd;
		
		@FindBy(xpath="//span[text()='Log in to Facebook']")
		private WebElement Title;
	
		
//		intilation
		

		public FB_login(WebDriver driver) {
			
			PageFactory.initElements(driver,this);
			
		}

		
//		utilization     
		public void getUserName(String user) {
			 UserName.sendKeys(user);
		}


		public void getPwrd(String pass) {
			 pwrd.sendKeys(pass);
		}
		
		public String getTitle() {
			
			return Title.getText();
		}
		
		
//		busness logic
		public void login(String user,String pass) {
			UserName.sendKeys(user);
			pwrd.sendKeys(pass);
		}
	

}

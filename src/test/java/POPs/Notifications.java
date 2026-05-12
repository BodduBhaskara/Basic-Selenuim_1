package POPs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Notifications {

	public static void main(String[] args) {
		ChromeOptions option=new ChromeOptions();
		
// to disabled the notifications
		option.addArguments("--disable-notifications");
//		to lunch the browser in head less mode
		option.addArguments("--headless=new");
		
		WebDriver driver=new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/?utm_campaign=788997081&utm_source=g_c&utm_medium=cpc&utm_term=e_easemytrip&adgroupid=39319940377&gad_source=1&gad_campaignid=788997081&gbraid=0AAAAADo_0-jNDGkAfasx7LSaM46GQTUXr&gclid=CjwKCAjwyYPOBhBxEiwAgpT8P3hc5R00KPixRetlm7qyoPMEEmvKIWsAQ1q8-ow-06HghUiF_qUjdBoCFIwQAvD_BwE");
		 System.out.println("hello");
		 driver.quit();
	}

}

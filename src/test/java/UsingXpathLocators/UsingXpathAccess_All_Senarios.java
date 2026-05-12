package UsingXpathLocators;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class UsingXpathAccess_All_Senarios {

	public static void main(String[] args) throws InterruptedException {
//		launch the bowser
		WebDriver driver=new EdgeDriver();
		
//		maximize the browser
		driver.manage().window().maximize();
//		navigate to an application
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		
//		identify the search text field and pass the text
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("ASUS Vivobook 16");
//		identifty the search icon and click on it
		
		driver.findElement(By.id("nav-search-submit-button")).click();	
	
		Thread.sleep(3000);
//		find the price and print it 
		WebElement price= driver.findElement(By.xpath("//span[contains(text(),'Vivobook 16, Intel Core i5-134')]/ancestor::div[contains(@class,'a-section a-spacing-small a-spacing-top-small')]/descendant::span[contains(@class,'a-price-whole')]"));
		Thread.sleep(3000);
		System.out.println(price.getText());
//		close the browser
		driver.quit();
	/*
	 * front and back 
ASUS Vivobook 16, Snapdragon X, 16GB RAM, 512GB SSD, FHD+ 16", Windows 11, Office Home 2024, Quiet Blue, 

https://www.amazon.in/ASUS-Vivobook-Snapdragon-Qualcomm-X1607QA-MB049WS/dp/B0DX1VZDTG/ref=pd_ci_mcx_mh_mcx_views_0_title?pd_rd_w=BrSl0&content-id=amzn1.sym.9fc5ed38-af19-4c4a-9bcd-9471447b93a5%3Aamzn1.symc.30e3dbb4-8dd8-4bad-b7a1-a45bcdbc49b8&pf_rd_p=9fc5ed38-af19-4c4a-9bcd-9471447b93a5&pf_rd_r=KCJ60011PXQAMNFVSPJM&pd_rd_wg=AwPb7&pd_rd_r=5824b01f-28a8-44f6-8d94-1a1407501852&pd_rd_i=B0DX1VZDTG&th=1


//span[contains(@class,'a-size-large product-title-word-break')]/../../../../div[contains(@id,'apex_desktop')]/div/div/div[contains(@id,'corePriceDisplay_desktop_feature_div')]/div/span[contains(@class,'a-price aok-align-center')]/span/span[contains(@class,'a-price-whole')]

//span[contains(@class,'a-size-large')]/../../../../div[contains(@id,'apex_desktop')]/div/div/div[contains(@id,'corePriceDisplay')]/div/span[contains(@class,'a-price aok')]/span/span[contains(@class,'a-price-whole')]



___________________________________________________________________________________________________________________________________________________________
by using parent and child

//span[contains(@class,'a-size-large product-title-word-break')]/parent::h1/parent::div/parent::div/parent::div/child::div[contains(@id,'apex_desktop')]/child::div/child::div/child::div[contains(@id,'corePriceDisplay')]/child::div/child::span[contains(@class,'a-price')]/child::span/child::span[contains(@class,'a-price-whole')]

_________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________

by using ancestor and descendant

//span[contains(@class,'a-size-large product-title-word-break')]/ancestor::div[@id="centerCol"]/descendant::span[contains(@class,'a-price-whole')]
_________________________________________________________________________________________________
By using following sibling
//span[contains(@class,'a-size-large product-title-word-break')]/ancestor::div[@id="centerCol"]/descendant::span[contains(@class,'a-price-symbol')]/following-sibling::span
_________________________________________________________________________________________________
by using preceding sibling

//span[contains(@class,'a-size-large product-title-word-break')]/ancestor::div[@id="centerCol"]/descendant::span[contains(@class,'a-price-whole')]/preceding-sibling::span



	 * 
	 * 
	 * 
	 * 
	 * 
	 * */	
		
		
		
		
		
		
		
	}

}

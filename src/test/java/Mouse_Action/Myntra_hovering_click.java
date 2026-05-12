package Mouse_Action;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Myntra_hovering_click {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.myntra.com/");
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		
		wait.until(ExpectedConditions.titleContains("Online Shopping for Women, Men, Kids Fashion & Lifestyle - Myntra"));

		Actions mouse=new Actions(driver);
		
//		by using link text not working for this 
		
//		Hover to men
		WebElement ele=driver.findElement(By.xpath("//a[text()='Men']"));
		wait.until(ExpectedConditions.visibilityOf(ele));	
		mouse.moveToElement(ele).perform();
//			Click on formal shirt
		WebElement ele2=driver.findElement(By.xpath("//a[text()='Formal Shirts']"));
		
		 mouse.moveToElement(ele2).perform();
		 mouse.doubleClick(ele).perform();
//		 quit method
		 driver.quit();
		 
		 
	}

}

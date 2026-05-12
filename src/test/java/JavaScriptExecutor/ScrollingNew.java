package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class ScrollingNew {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement laptop=driver.findElement(By.linkText("14.1-inch Laptop"));
		
		WebElement computer=driver.findElement(By.linkText("Build your own expensive computer"));
		
		// scroll to the Webelement using javaScriptExcecutor
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].scrollIntoView(false)", laptop);
		
		Thread.sleep(4000);
		
		js.executeScript("arguments[0].scrollIntoView(false)", computer);
		
		Thread.sleep(4000);
			
		
//		
		js.executeScript("window.scrollby(0,500)");
		
		
		

	}

}

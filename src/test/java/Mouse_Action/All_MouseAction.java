package Mouse_Action;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class All_MouseAction {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://vinothqaacademy.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.titleContains("Vinoth Tech Solutions – Empowering Tech Careers"));
		
		Actions mouse = new Actions(driver);
//		hover to demoSite
		WebElement ele=driver.findElement(By.xpath("//div[contains(@class,'col')]/div/div/ul/li/a[text()='Demo Sites']"));
		wait.until(ExpectedConditions.visibilityOf(ele));
		mouse.moveToElement(ele).perform();
		
//		hover to practice automation
		WebElement ele1=driver.findElement(By.xpath("//div[contains(@class,'col')]/div/div/ul/li/ul/li/a[text()='Practice Automation']"));
		mouse.moveToElement(ele1).perform();
		
//      hover to mouse event and click		
		WebElement ele2=driver.findElement(By.xpath("//div[@class='collapse navbar-collapse pull-right']/ul/li[5]/ul/li/ul/li/a[text()='Mouse Event']"));
		
		wait.until(ExpectedConditions.visibilityOf(ele2));
		mouse.moveToElement(ele2).perform();

		mouse.doubleClick(ele2).perform();
//		got to mouse-event page
		
		
//		click on double
		WebElement ele3=driver.findElement(By.xpath("//button[@id='doubleBtn']"));
		wait.until(ExpectedConditions.titleContains("Demo Site – Mouse Event – Vinoth Tech Solutions"));
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		mouse.doubleClick(ele3).build().perform();
//		click on right click	
		ele3=driver.findElement(By.xpath("//button[@id='rightBtn']"));
		
		mouse.contextClick(ele3).perform();
		
//	drag and drop	

		WebElement l1=driver.findElement(By.xpath("//div[text()='Drag Me']"));
		WebElement l2= driver.findElement(By.xpath("//div[text()='Drop Here']"));
		
		mouse.dragAndDrop(l1, l2).perform();
		
		
//		slider
		
		WebElement l3=driver.findElement(By.xpath("//div[@id='handle_max']"));
		WebElement l4= driver.findElement(By.xpath("//div[@aria-valuenow='819']"));
		mouse.dragAndDrop(l3, l4).perform();		
		
//		wait.until(ExpectedConditions.titleContains("Demo Site – Mouse Event – Vinoth Tech Solutions"));

		

	}

}

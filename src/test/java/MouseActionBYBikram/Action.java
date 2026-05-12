package MouseActionBYBikram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://vinothqaacademy.com/");
	Actions mouse = new Actions(driver);
	
	WebElement ele = driver.findElement(By.xpath("//div[@class='col-md-9 col-sm-9 col-sm-offset-0 hidden-xs hidden-sm']//a[text() = 'Demo Sites']"));
	
	
	mouse.moveToElement(ele).perform();
	WebElement ele1 = driver.findElement(By.xpath("//div[@class='col-md-9 col-sm-9 col-sm-offset-0 hidden-xs hidden-sm']//a[text()='Practice Automation']"));
     mouse.moveToElement(ele1).perform();
WebElement ele2 = driver.findElement(By.xpath("//div[@class='col-md-9 col-sm-9 col-sm-offset-0 hidden-xs hidden-sm']//a[text() ='Mouse Event']"));
    mouse.moveToElement(ele2).perform();
    mouse.doubleClick(ele2).perform();
    Thread.sleep(3000);
    WebElement ele3 = driver.findElement(By.id("doubleBtn"));
    mouse.doubleClick(ele3).perform();
    Thread.sleep(3000);
    WebElement ele4 = driver.findElement(By.id("rightBtn"));
    mouse.contextClick(ele4).perform();
    WebElement ele5 = driver.findElement(By.id("dragItem"));
    WebElement ele6 = driver.findElement(By.id("dropZone"));
    mouse.dragAndDrop(ele5, ele6).perform();
    

}
}

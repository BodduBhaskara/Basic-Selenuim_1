package p1;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class hi {
	  @Test
	  public void contactwithorg() throws InterruptedException {
	    ChromeDriver chromeDriver=null;
	    String Browser = "chrome";
	    String lastname = "Tommy";
	    WebDriver driver = null;
	    if (Browser.equals("chrome")) {
	      chromeDriver = new ChromeDriver();
	    } else if (Browser.equals("edge")) {
	      EdgeDriver edgeDriver = new EdgeDriver();
	    } else if (Browser.equals("Firefox")) {
	      FirefoxDriver firefoxDriver = new FirefoxDriver();
	    } else {
	      chromeDriver = new ChromeDriver();
	    } 
	    chromeDriver.manage().window().maximize();
	    chromeDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10L));
	    chromeDriver.get("http://localhost:8888/index.php?action=Login&module=Users");
	    chromeDriver.findElement(By.name("user_name")).sendKeys(new CharSequence[] { "admin" });
	    chromeDriver.findElement(By.name("user_password")).sendKeys(new CharSequence[] { "tiger" });
	    chromeDriver.findElement(By.id("submitButton")).click();
	    if (chromeDriver.getCurrentUrl().contains("Home")) {
	      System.out.println("Home Page Should Be Displayed");
	    } else {
	      System.out.println("Login Test Fail");
	    } 
	    chromeDriver.findElement(By.linkText("Contacts")).click();
	    chromeDriver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	    chromeDriver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(new CharSequence[] { lastname });
	    chromeDriver.findElement(By.xpath("//img[@alt='Select']")).click();
	    String parentwindow = chromeDriver.getWindowHandle();
	    Set<String> allwindows = chromeDriver.getWindowHandles();
	    for (String all : allwindows) {
	      chromeDriver.switchTo().window(all);
	      if (chromeDriver.getCurrentUrl().contains("module=Accounts&action=Popup")) {
	        System.out.println("controle in child page");
	        chromeDriver.findElement(By.xpath("//a[text()='Astra']")).click();
	        break;
	      } 
	      System.out.println("controle in parent page");
	    } 
	    chromeDriver.switchTo().window(parentwindow);
	    chromeDriver.findElement(By.xpath("//input[contains(@title,'Save')]")).click();
	    WebElement info = chromeDriver.findElement(By.xpath("//span[contains(text(),'Contact Information')]"));
	    if (info.isDisplayed()) {
	      System.out.println("Header displayed");
	    } else {
	      System.out.println("Header not displayed");
	    } 
	    chromeDriver.findElement(By.linkText("Contacts")).click();
	    chromeDriver.findElement(By.xpath("//a[text()='" + lastname + "']/../..//a[text()='del']")).click();
	    chromeDriver.switchTo().alert().accept();
	    Thread.sleep(2000L);
	    WebElement Adminicon = chromeDriver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
	    Actions act = new Actions((WebDriver)chromeDriver);
	    act.moveToElement(Adminicon).perform();
	    chromeDriver.findElement(By.xpath("//a[text()='Sign Out']")).click();
	    System.out.println("SignOut Successfully");
	    chromeDriver.quit();
	  }
	}

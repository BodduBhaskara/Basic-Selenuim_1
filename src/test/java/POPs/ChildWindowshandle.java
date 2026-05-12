package POPs;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class ChildWindowshandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().minimize();
		String parent=driver.getWindowHandle();
		
		driver.findElement(By.id("newTabBtn")).click();
		 ArrayList<String> wid = new ArrayList(driver.getWindowHandles());
		 
		 driver.switchTo().window(wid.get(1));
		 Thread.sleep(3000);
		 driver.switchTo().window(wid.get(0)); 
		 Thread.sleep(3000);
		 driver.switchTo().window(wid.get(1)); 
		 
		 driver.quit();
		
	}

	
		
	

}

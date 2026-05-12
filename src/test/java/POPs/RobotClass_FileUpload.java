package POPs;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotClass_FileUpload {

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://the-internet.herokuapp.com/upload");

		WebElement upload = driver.findElement(By.xpath("//input[@id='file-upload']"));
		Robot robot = new Robot();

		StringSelection path = new StringSelection("C:\\Users\\LENOVO\\Downloads\\IMG_20251108_092552.jpg");

		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(path, null);
//		Action Class
		Actions a = new Actions(driver);

		a.click(upload).perform();
		Thread.sleep(3000);
// press the ctrl +v button		
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(3000);
//	realse the press keys	

		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		Thread.sleep(3000);
//	press and realse the enter button	
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(3000);

	}

}

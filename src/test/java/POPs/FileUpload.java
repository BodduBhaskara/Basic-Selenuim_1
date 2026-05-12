package POPs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://the-internet.herokuapp.com/upload");
		
		WebElement ele=driver.findElement(By.xpath("//input[@id='file-upload']"));
	//	ele.click();
		ele.sendKeys("C:\\Users\\LENOVO\\Downloads\\IMG_20251108_092552.jpg");
		driver.quit();
	}

}

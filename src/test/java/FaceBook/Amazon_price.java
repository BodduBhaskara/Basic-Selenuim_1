package FaceBook;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Amazon_price {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[@role='button']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@class='nw1UBF v1zwn25']")).sendKeys("toy"+Keys.ENTER);
		
		Thread.sleep(3000);

		WebElement ele =driver.findElement(By.xpath("//a[contains(text(),'VHD Wooden Alphabet')]/ancestor::div[@class='RGLWAk']/descendant::div[@class='hZ3P6w']"));
		
		System.out.println(ele.getText());
		

	}

}

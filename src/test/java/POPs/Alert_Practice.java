package POPs;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Practice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
//		js alert
		
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		 Alert al = driver.switchTo().alert();
		 Thread.sleep(3000);
		 al.accept();
		 
//		 js confirm
		 
		 driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		 
		  al = driver.switchTo().alert();
		  System.out.println(	 al.getText());
		 
		 
		 Thread.sleep(3000);
		 al.accept();
//		 
		 driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		 
		  al = driver.switchTo().alert();
		  System.out.println(al.getText());
		 
		 al.sendKeys("java");
		 Thread.sleep(3000);
		 al.accept();
		 
		
		
		

	}

}

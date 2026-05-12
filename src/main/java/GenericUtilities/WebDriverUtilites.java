package GenericUtilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class WebDriverUtilites {

	public WebDriver driver = null;

//	launch the browser
	public void launchTheBrowser() {

		driver = new EdgeDriver();
	}

//	Maximize the window

	public void maximizeMethod() {
		driver.manage().window().maximize();
	}

//	minimize thw window

	public void minimizeMethod() {
		driver.manage().window().minimize();
	}

//	using to an navigate to an application
	public void getMethod(String url) {
		driver.get(url);

	}

//	using to capture the title
	public String getTitleMethod() {
		String title=driver.getTitle();
		return title;
	}

//	using for capture the url
	public String getCurrentUrlMethod() {
		String title= driver.getCurrentUrl();
		return title;
	}

//	using source code of the webpage

	public String getPageSourceMethod() {
		 String source = driver.getPageSource();
		 return source ; 
	}

//	using close the window

	public void closeMethod() {
		driver.close();
	}
//	using close the window

	public void quitMethod() {
		driver.quit();
	}

//	Manage the full screen
	public void fullscreenMethod() {
		driver.manage().window().fullscreen();
	}

// find the size of window
	public Dimension getSizeMethod() {
		Dimension dim = driver.manage().window().getSize();
		return dim;
	}

//	set the re-size of window
	public void setSizeMethod(int width, int height) {
		driver.manage().window().setSize(new Dimension(width, height));

	}

//	find the postion
	public Point getPositionMethod() {
		Point p = driver.manage().window().getPosition();
		return p;
	}

//	set the size of  the postion
	public void setPositionMethod(int x, int y) {
		driver.manage().window().setPosition(new Point(x, y));

	}

//	identify through the text
////	public void findElementBylinkTextMethod(String element) {
//		driver.findElement(By.linkText(element)).click();
//
//	}

//		identify through the id element
//	public void findElementByIdMethod(String element) {
//		driver.findElement(By.id(element)).click();
//	}

//	identify identify through the element 

//	public void findElementMethods() {
//		ArrayList<String> a=new ArrayList() 
//		driver.findElements(null)
//	}

//	navigate fot previos page
	public void backMethod() {
		driver.navigate().back();
	}

//	navigate fot next page
	public void forwardMethod() {
		driver.navigate().forward();
	}

//	refresh the webpage
	public void refreshMethod() {
		driver.navigate().refresh();
	}

//	navigate to an new url
	public void navigateToMethod(String url) {
		driver.navigate().to(url);
	}

//	navigate to an new url
	public void navigateToNewMethod(String url) throws MalformedURLException {
		driver.navigate().to(new URL(url));
	}

// get WindowHandle
//	public String getWindowHandleMethod() {
//		return driver.getWindowHandle();
//	}

	public String fetchOneWindowID() {
		String wid = driver.getWindowHandle();
		return wid;
	}
	
//	fetch all the window ids opened on browser
	public Set<String> fetchAllwindowsIds(){
	  Set<String> wids =driver.getWindowHandles();
	return wids;
	}
	
//	swith void driver control to child window
	public void swithchtoWindow(String id) {
		driver.switchTo().window(id);
	}
	
}
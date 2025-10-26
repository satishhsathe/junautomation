package alerts_howtouse;

import java.awt.Dimension;
import java.awt.Window;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class childwindowspopup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://skpatro.github.io/demo/links/");
		driver.manage().window().maximize();
		//org.openqa.selenium.Dimension dm = new org.openqa.selenium.Dimension(700,900);
		//driver.manage().window().setSize(dm);
		((JavascriptExecutor)driver).executeScript("document.body.style.zoom='70%';");
		//below is for handle the Hidden – division Popup
		driver.findElement(By.name("NewWindow")).click();
		Set<String> windowids = driver.getWindowHandles();
		Iterator<String> it = windowids.iterator();
		String parentwindow = it.next();
		String childwindow = it.next();
		driver.switchTo().window(childwindow);
		driver.manage().window().maximize();
		driver.close();
		Thread.sleep(5000);
		driver.switchTo().window(parentwindow);// or another way 
	//	driver.switchTo().defaultContent();
		driver.findElement(By.name("home")).click();
		
		
	}

}

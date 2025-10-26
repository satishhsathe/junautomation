package alerts_howtouse;

import java.awt.Dimension;
import java.awt.Window;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class Hiddenalerts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		//org.openqa.selenium.Dimension dm = new org.openqa.selenium.Dimension(700,900);
		//driver.manage().window().setSize(dm);
		((JavascriptExecutor)driver).executeScript("document.body.style.zoom='70%';");
		//below is for handle the Hidden – division Popup
		driver.findElement(By.className("commonModal__close")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//li[@class=\"menu_Hotels\"]")).click();
		
	}

}

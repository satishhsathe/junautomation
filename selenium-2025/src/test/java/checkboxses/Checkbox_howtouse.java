package checkboxses;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox_howtouse {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationcentral.com/demo/checkboxes.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(3));
		((JavascriptExecutor) driver).executeScript("document.body.style.zoom='75%';");
		WebElement ckbox = driver.findElement(By.xpath("//span[text() =\"Option 1\"]"));
		ckbox.click();
		Thread.sleep(3000);
		ckbox.click();
		// driver.close();

		// Select all Check boxes
		List<WebElement> chkboxes = driver.findElements(By.xpath("//label[@class='simple-checkbox-container']"));
		for (int i = 0; i < chkboxes.size(); i++) {
			chkboxes.get(i).click();

		}

		// using for each
		Thread.sleep(3000);
		for (WebElement j : chkboxes) {
			j.click();
		}

		// to select last 2 checkboxses
		Thread.sleep(3000);
		for (int i = 1; i < chkboxes.size(); i++) {
			chkboxes.get(i).click();

		}
	}

}

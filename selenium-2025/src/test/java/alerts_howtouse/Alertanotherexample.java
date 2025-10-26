package alerts_howtouse;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertanotherexample {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationcentral.com/demo/alerts.html");
		driver.findElement(By.xpath("//button[@class=\"bg-blue-500 text-white px-4 py-2 rounded\"]")).click();
		Thread.sleep(5000);
		driver.switchTo().alert().accept();

		String alerttxt = driver.findElement(By.id("alert-message")).getText();

		System.out.println(alerttxt);

		// Alert 2 Prompt alert

		driver.findElement(By.xpath("//button[@data-target=\"prompt-tab\"]")).click();

		driver.findElement(By.xpath("//button[@class='bg-green-500 text-white px-4 py-2 rounded']")).click();
		Alert myalert = driver.switchTo().alert();
		myalert.sendKeys("Automation");
		myalert.accept();
		String alertxt1 = driver.findElement(By.id("prompt-message")).getText();
		System.out.println(alertxt1);
		//Cancel the alert
		driver.findElement(By.xpath("//button[@data-target=\"prompt-tab\"]")).click();
		driver.findElement(By.xpath("//button[@class='bg-green-500 text-white px-4 py-2 rounded']")).click();
		driver.switchTo().alert();
		Thread.sleep(5000);
		myalert.sendKeys("Automation");
		Thread.sleep(5000);
		myalert.dismiss();
		String alertxt2 = driver.findElement(By.xpath("//p[contains(text(), 'Prompt was cancelled')]")).getText();
		System.out.println(alertxt2);

	}

}

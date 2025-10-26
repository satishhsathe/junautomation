package dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Simpledropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.facebook.com/reg/?entry_point=logged_out_dialog&next=%2FPHP%2F");
		driver.manage().window().maximize();
		// create web element for belwo line
		WebElement day = driver.findElement(By.name("birthday_day"));

		Select st = new Select(day);
		st.selectByValue("29");
		Thread.sleep(3000);
		//System.out.println(day.getText());
		boolean b = day.isSelected();
		System.out.println(b);
		if (day.isSelected()) 
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("failed");
		}
		
		WebElement month = driver.findElement(By.name("birthday_month"));
		Select stmnth = new Select(month);
			stmnth.selectByValue("12");
			
			WebElement year = driver.findElement(By.name("birthday_year"));
			Select yr = new Select(year);
			yr.selectByValue("1990");
			
			boolean y = year.isSelected();
			System.out.println(y);
			
		
	}

}

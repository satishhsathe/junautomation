package com.selenium;

import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Preactise01 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver dr = new ChromeDriver();//launching Browser
		//dr.get("https://www.shaadi.com/");
		URL ur = new URL("https://www.shaadi.com/");
		dr.manage().window().maximize();
		String actual =dr.getTitle();
			//printing title of page
			System.out.println(actual);
			String expected = "Shadi.com | Matrimony Site for Indian & Pakistani Professionals in USA";
			if (expected.equals(actual))	
			{
				System.out.println("TC pass");
			}
			else
			{
				System.out.println("TC  failed");
			}
			
			dr.findElement(By.className("btn-primary HomepageV2_formBtn__s9KVe")).click();

Thread.sleep(5000);
dr.manage().timeouts();
				
		//dr.quit();// This method closes all browser windows and tabs opened by the WebDriver instance. 
	/*	dr.close() ->If multiple windows or tabs are open, close() 
		//will only affect the one that is currently active and controlled by the WebDriver instance.
		//This method closes only the currently focused browser window or tab.*/
			
	}

}

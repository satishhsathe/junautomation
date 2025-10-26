package com.selenium;

import java.awt.Dimension;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handlemultiplewindows {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		// driver.manage().window().maximize();
		// driver.manage().window().minimize();
		driver.get("https://opensource-demo.orangehrmlive.com");
		// getWindowHandle() -> get the id of the window, it will retuen string - for
		// single window
		/*
		 * String windowid = driver.getWindowHandle();//return id of single window
		 * 
		 * System.out.println(windowid);
		 */
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scroll(0,500)");
		Thread.sleep(5000);

		// getWindowHandles() - for multiple window opwned the we can use
		// getWindowHandles - it will return list
		driver.findElement(By.xpath("//a[contains (text(),'OrangeHRM, Inc')]")).click();//open child window
	Set<String> windowids = driver.getWindowHandles();//return ids of multiple windows
	//using aaraylist
	 List<String> windowlist = new ArrayList(windowids);// here ewe are converting set into list
	 		/*String paretwindowid = windowlist.get(0);
			String childwindowid = windowlist.get(1);
			System.out.println(paretwindowid);
			System.out.println(childwindowid);*/
			/*
			for(int i=0;i<windowlist.size();i++)
			{
				String str=windowlist.get(i);
						System.out.println(str);//printing windowi ids
			}*/
	
	
	//reteive ides by using itrator method
	/*Iterator<String> it = windowids.iterator(); // this will return iterator object
	String parentwindowid = it.next();/// = it will give first windowsid
	String childwindowid = it.next();//child window id
	System.out.println(parentwindowid);
	System.out.println(childwindowid);*/
	
			
			////
			//how to use window id's for switching the focus of driver
			//fo each loop
			
			for(String windowid:windowlist)
			{
				System.out.println(windowid);
				String title=driver.switchTo().window(windowid).getTitle();
				System.out.println(title);
			}
			
			driver.close();//closing the broswer which is pointing currently
			driver.quit();//all closed all broswer opened by driver.
			
			// How to close specific browser
			
			for(String windowid:windowlist)
			{
				System.out.println(windowid);
				String title=driver.switchTo().window(windowid).getTitle();
				System.out.println(title);
			}

}
}

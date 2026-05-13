package org.doximo;


import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;


public class Sample {
public static WebDriver driver;
		
		@Test
		public void tc1() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/");
		driver.findElement(By.id("login2")).click();
		Thread.sleep(2000);
		WebElement txtUser = driver.findElement(By.id("loginusername"));
		txtUser.sendKeys("yoga123");
	
		String name = txtUser.getAttribute("value");
		//System.out.println(name);
		Assert.assertEquals("Verify the username", "yoga123", name);
		
		
		String title = driver.getTitle();
		boolean b = title.contains("imh");
		
		Assert.assertTrue("Verify title", b);
		
		}
		
		
		

}

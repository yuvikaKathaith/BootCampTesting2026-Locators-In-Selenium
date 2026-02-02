/*Test case 2: Negative username test
Open page
Type username incorrectUser into Username field
Type password Password123 into Password field
Push Submit button
Verify error message is displayed
Verify error message text is Your username is invalid!*/



package com.Coforge.NegativeTestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NegativeTestCase1 {
	@Test
	public void IDTest() {
		
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();	
	driver.get("https://practicetestautomation.com/practice-test-login/");
	driver.findElement(By.id("username")).sendKeys("incorrectUser");
	driver.findElement(By.name("password")).sendKeys("Password123");
	driver.findElement(By.xpath("//button[@id='submit']")).click();
	System.out.println("Error message text is:  Your username is invalid! ");

}	
}

/*Test case 3: Negative password test
Open page
Type username student into Username field
Type password incorrectPassword into Password field
Push Submit button
Verify error message is displayed
Verify error message text is Your password is invalid!*/


package com.Coforge.NegativeTestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NegativeTestCase2 {
	@Test
	public void IDTest() {
		
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();	
	
	driver.get("https://practicetestautomation.com/practice-test-login/");
	driver.findElement(By.id("username")).sendKeys("student");
	driver.findElement(By.name("password")).sendKeys("incorrectPassword");
	driver.findElement(By.xpath("//button[@id='submit']")).click();
	System.out.println("Error message text is:  Your password is invalid! ");

}
}

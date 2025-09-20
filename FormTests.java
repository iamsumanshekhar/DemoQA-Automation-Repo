package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTests extends BaseTest{
	
	@Test(groups = {"Smoke"})
	public void testTextBoxSubmission() {
		
		driver.get(baseUrl + "textbox");
		driver.findElement(By.id("userName")).sendKeys("Suman shekhar");
		driver.findElement(By.id("userEmail")).sendKeys("suman@gmail.com");
		driver.findElement(By.id("submit")).click();
		
		String outputName = driver.findElement(By.id("name")).getText();
		String outputEmail = driver.findElement(By.id("email")).getText();
		
		Assert.assertEquals(outputName, "Name:Suman shekhar");
		Assert.assertEquals(outputEmail, "Email:suman@gmail.com");
		
	}
	
	@Test(groups = {"Regression"})
	public void testCheckBoxSelection() {
		
		driver.get(baseUrl + "checkbox");
		driver.findElement(By.cssSelector("rct-icon-expand-close")).click();
		driver.findElement(By.cssSelector("label[for='tree-node-documents']")).click();
		
		String result = driver.findElement(By.id("result")).getText();
		
		Assert.assertTrue(result.contains("documents"));
	}

}

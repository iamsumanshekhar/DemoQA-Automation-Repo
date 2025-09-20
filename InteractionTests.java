package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InteractionTests extends BaseTest{
	
	@Test(groups = {"Smoke"})
	public void testHandlingAlerts() {
		driver.get(baseUrl + "alerts");
		driver.findElement(By.id("confirmButton")).click();
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		String message = driver.findElement(By.id("confirmResult")).getText();
		
		Assert.assertEquals(message, "You selected Ok");
	}
	
	@Test(groups = {"Regression"})
	public void testHandlingIFrames() {
		driver.get(baseUrl + "frames");
		driver.switchTo().frame("frame1");
		
		WebElement heading = driver.findElement(By.id("sampleHeading"));
		
		Assert.assertEquals(heading.getText(), "This is a sample page");
		
		driver.switchTo().defaultContent();
	}

}

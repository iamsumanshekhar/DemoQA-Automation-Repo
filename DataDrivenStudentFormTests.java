package tests;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenStudentFormTests extends BaseTest{
	
	@DataProvider(name = "studentData")
	public Object[][] studentDataProvider(){
		return new Object[][] {
			{"Suman", "Shekhar", "suman@gmail.com", "Male", "8743607843"},
			{"Sangeeta", "sushree", "Sushree@gmail.com", "Female", "6945380986"}
		};
	}
	
	@Test(dataProvider = "studentData", groups = {"Regression"})
	public void testStudentFormSubmission(String firstName, String lastName, String email, String gender, String mobile) {
		driver.get(baseUrl + "automation-practice-form");
		driver.findElement(By.id("firstName")).sendKeys(firstName);
		driver.findElement(By.id("lastName")).sendKeys(lastName);
		driver.findElement(By.id("userEmail")).sendKeys(email);
		driver.findElement(By.id("genterWrapper")).click();
		driver.findElement(By.id("userNumber")).sendKeys(mobile);
		driver.findElement(By.id("submit")).click();
		
		
	}

}

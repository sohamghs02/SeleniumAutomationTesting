package com.ibm.testExceptions;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test1 {
static WebDriver driver;
static WebDriverWait wait;
	
	public static void verifyExcepions() throws ElementNotInteractableException {
		
		// Open page
		driver.findElement(By.linkText("Test Exceptions")).click();

		// Click Add button
		driver.findElement(By.id("add_btn")).click();

		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
		        By.cssSelector("input[type='text']"), 1));

		// Get second input field (index starts from 0)
		List<WebElement> inputs = driver.findElements(By.cssSelector("input[type='text']"));
		WebElement secondInput = inputs.get(1);

		// Type text
		secondInput.sendKeys("Burger");

		// Click Save
		driver.findElement(By.name("Save")).click();
		
		String actual = secondInput.getAttribute("value");
		if(actual == "Burger") {
			System.out.println("Input Saved");
		}else {
			System.out.println("Input not saved");
		}
	    
	}

	public static void setUp() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public static void getApp(String url) {
		driver.get(url);
		
//		driver.navigate().to(url);
	}
	
	public static void verifyHomePage() {
		String actualTitle = driver.getTitle();
		String expTitle = "Practice | Practice Test Automation";
		if(expTitle.equalsIgnoreCase(actualTitle)) {
			System.out.println("The test pass as we are landing on intended page");
		}else {
			System.out.println("The test fails");
		}
	}
	
	public static void tearDown(){
//		Thread.sleep(4000);
		driver.close();
	}
	
	public static void main(String[] args) throws ElementNotInteractableException  {
		setUp();
		getApp("https://practicetestautomation.com/practice/");
		verifyHomePage();
		try {
			verifyExcepions();
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}finally {
			tearDown();
		}
	}
}
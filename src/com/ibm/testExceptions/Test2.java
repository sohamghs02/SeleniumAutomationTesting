package com.ibm.testExceptions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Test2 {
	static WebDriver driver;
	
	public static void cheatSheetLogin() throws InterruptedException {
		driver.findElement(By.id("form_first_name_7")).sendKeys("Soham");
		driver.findElement(By.id("form_email_7")).sendKeys("sohamghs02@gmail.com");
		driver.findElement(By.className("mailpoet_submit")).click();
		Thread.sleep(4000);
		String word = "Confirm you’re not a robot";
		String content = driver.findElement(By.className("post-title")).getText();
		if(word.equalsIgnoreCase(content)) {
			System.out.println("TEST PASSED");
		}
		else {
			System.out.println("TEST FAILED");
		}
	}
	
	public static void setup() {
//		driver = new ChromeDriver();
//		driver = new FirefoxDriver();
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	public static void getApp(String url) {
		driver.get(url);
		//driver.navigate().to("https://www.selenium.dev/downloads/");
	}
	
	public static void verifyHomePage() {
		String actTitle = driver.getTitle();
		String expTitle = "Practice Test Automation | Learn Selenium WebDriver";
		
		if(expTitle.equalsIgnoreCase(actTitle)) {
			System.out.println("The Test Pass....");
		}
		else {
			System.out.println("The Test Fails");
		}
	}
	
	public static void tearDown() throws InterruptedException {
		Thread.sleep(4000); driver.close();
	}
	
	public static void main(String args[]) throws InterruptedException {
		setup(); 
		getApp("https://practicetestautomation.com/");
		verifyHomePage();
		cheatSheetLogin();
		tearDown();		
	}
}

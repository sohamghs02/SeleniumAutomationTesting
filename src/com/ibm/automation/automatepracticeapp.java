package com.ibm.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class automatepracticeapp {
	static WebDriver driver;
	
	public static void verifyLogin() {
		driver.findElement(By.linkText("Test Login Page")).click();
		driver.findElement(By.name("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		
		String expTitle = "Logged In Successfully | Practice Test Automation";
		String actTitle = driver.getTitle();
		
		if(actTitle.equalsIgnoreCase(expTitle)) {
			System.out.println("Login Successfull");
		}
		else {
			System.out.println("Try Login Again.....");
		}
	}
	
	public static void setup() {
//		driver = new ChromeDriver();
//		driver = new FirefoxDriver();
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(45));
	}
	
	public static void getApp(String url) {
		driver.get(url);
		//driver.navigate().to("https://www.selenium.dev/downloads/");
	}
	
	public static void verifyHomePage() {
		String actTitle = driver.getTitle();
		String expTitle = "Practice | Practice Test Automation";
		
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
		getApp("https://practicetestautomation.com/practice/");
		verifyHomePage();
		verifyLogin();
		tearDown();		
	}
}

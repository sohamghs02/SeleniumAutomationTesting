import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class t1 {
	
	static WebDriver driver;
	
	static Alert al;
	
	static public void setup() {
		driver = new EdgeDriver(); driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(45));
	}
	
	static public void getApp() throws InterruptedException {
		driver.get("file:///C:/Users/SohamGhosh/eclipse-workspace/DemoSeleniumAutomation/myWebApp/index.html");
		
		al = driver.switchTo().alert();
		
		System.out.println(al.getText());
		
		Thread.sleep(2000);
		
		al.dismiss();
		
	}
	
	static public void navigate() throws InterruptedException {
		
		String parentWin = driver.getWindowHandle();
		
		driver.findElement(By.partialLinkText("google")).click();
		
		driver.findElement(By.partialLinkText("yahoo")).click();
		
		driver.findElement(By.partialLinkText("rediff")).click();
		
		Set<String> wins = driver.getWindowHandles();
		
		int i = 0;
		
		for(String win : wins) {
			i++;
			
			if(i == 2) {
				driver.switchTo().window(win);
				System.out.println(driver.getTitle());
				break;
			}
		}
		
		Thread.sleep(4000);
		
		driver.switchTo().window(parentWin);
		
		Thread.sleep(4000);
		
		System.out.println("Back to parent win: " + driver.getTitle());
	}
	
	public static void tearDown() {
		driver.quit();
	}
	
	public static void main(String[] args) throws InterruptedException {
		setup(); getApp(); navigate(); tearDown();
	}

}
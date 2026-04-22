package webdrivermethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Facebook")).click();
		driver.findElement(By.linkText("Twitter")).click();
		driver.findElement(By.linkText("YouTube")).click();
		String pID = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		Thread.sleep(2000);
		allIds.remove(pID);
		System.out.println(allIds);
		for (String id : allIds) {
			driver.switchTo().window(id);
			if(driver.getTitle().contains("YouTube")) {
			Thread.sleep(1000);			
			driver.close();
			break;
			}
		}	
	}
}

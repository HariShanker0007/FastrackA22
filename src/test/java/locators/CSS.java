package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSS {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		driver.findElement(By.name("email")).sendKeys("ASDFGHJK");
		driver.findElement(By.name("pass")).sendKeys("SDFGHJ123");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("div[aria-label='Log in']")).click();
		
	}
}

package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.netflix.com/in/");
		driver.findElement(By.name("email")).sendKeys("asdfghjkl;");
		driver.findElement(By.xpath("(//button[text()='Get Started'])[1]")).click();
	//	driver.switchTo().window("");
		
	}
}

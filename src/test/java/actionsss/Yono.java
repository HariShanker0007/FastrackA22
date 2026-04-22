package actionsss;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Yono {
	public static void main(String[] args) throws Throwable {
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[contains(@class,'icon-cancel')]")).click();
		driver.findElement(By.id("userName")).sendKeys("hari12300");
		driver.findElement(By.id("password")).sendKeys("9845631");
		Thread.sleep(2000);
		WebElement icon = driver.findElement(By.xpath("//button[@tabindex='0']"));
		Actions act = new Actions(driver);
		act.clickAndHold(icon).perform();
		Thread.sleep(2000);
		act.release(icon).perform();
		Thread.sleep(3000);
		driver.quit();
	}
}

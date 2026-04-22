package webeElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Submit {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		WebElement storeTF = driver.findElement(By.id("small-searchterms"));
//		storeTF.sendKeys("Mobiles");
//		Thread.sleep(2000);
//		storeTF.clear();
//		Thread.sleep(2000);
//		storeTF.sendKeys("Mobiles");		
//		WebElement searchBtn = driver.findElement(By.xpath("//input[@value='Search']"));
//		searchBtn.submit();
		driver.get("https://www.netflix.com/in/");
		WebElement signIN = driver.findElement(By.linkText("Sign In"));
		signIN.click();
		
	}
}

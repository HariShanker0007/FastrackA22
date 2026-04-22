package sync;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Iwait {
	public static void main(String[] args) throws Throwable {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			//3 rd line of Code implicitlyWait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
			
			driver.get("https://www.shoppersstack.com/");
			driver.findElement(By.xpath("//img[@alt='iphone']")).click();
			driver.findElement(By.id("Check Delivery")).sendKeys("541263");
			WebElement check = driver.findElement(By.id("Check"));
			
			/*
			//explicit wait/ Webdriver wait
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
			wait.until(ExpectedConditions.elementToBeClickable(check)).click();	
			*/
			
			
			
	}
}

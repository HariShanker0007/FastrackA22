package webeElementMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PhoneColor {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphones", Keys.ENTER);
		List<WebElement> element = driver.findElements(By.xpath(
				"//span[.='Apple iPhone 16 Pro Max, US Version, 256GB, Desert Titanium - Unlocked (Renewed)']/../../../../..//a[@class='a-link-normal']"));
		for (WebElement webElement : element) {
			System.out.println(webElement.getAttribute("aria-label"));
		}
	}
}

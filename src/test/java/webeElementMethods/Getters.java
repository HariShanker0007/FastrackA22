package webeElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getters {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		WebElement text = driver.findElement(By.xpath("//label[@for='pollanswers-1']"));
//		System.out.println(text.getText());
		driver.get("https://www.instagram.com/?flo=true");
		Thread.sleep(2000);
		WebElement logBtn = driver.findElement(By.xpath("//div[@tabindex='-1']"));
//		System.out.println(logBtn.getAttribute("aria-label"));
//		System.out.println(logBtn.getCssValue("--attachment-footer-background"));
//		System.out.println(logBtn.getText());
//		System.out.println(logBtn.getSize());
//		System.out.println(logBtn.getLocation());
//		System.out.println(logBtn.getTagName());
//		System.out.println(logBtn.getRect());
		System.out.println(logBtn.isSelected());
		System.out.println(logBtn.isEnabled());
		System.out.println(logBtn.isDisplayed());
	}
}

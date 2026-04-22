package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathSurro {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/s?k=iphones&ref=nb_sb_noss");
		Thread.sleep(2000);
//		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphones", Keys.ENTER);
//		Thread.sleep(2000);
//		driver.findElement(By.xpath(
//				"//span[.='iPhone Air 256 GB: Thinnest iPhone Ever, 16.63 cm (6.5″) Display with Promotion up to 120Hz, Powerful A19 Pro Chip, Center Stage Front Camera, All-Day Battery Life; Sky Blue']/../../../..//span[.='Add to cart']"))
//				.click();
		
		List<WebElement> cartBtn = driver.findElements(By.name("submit.addToCart"));
		for (int i = 0; i <=4; i++) {
			cartBtn.get(i).click();
		}
		
	}
}

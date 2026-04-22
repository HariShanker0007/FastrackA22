package prac;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonLowestMobile {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in");
		// Search mobiles
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobiles");
		driver.findElement(By.id("nav-search-submit-button")).click();

		Thread.sleep(3000);

		// Get all product cards
		List<WebElement> products = driver.findElements(By.xpath("//div[@data-component-type='s-search-result']"));

		int lowestPrice = Integer.MAX_VALUE;
		String lowestMobile = "";

		for (WebElement product : products) {

			try {

				String name = product
						.findElement(By.xpath(".//span[@class='a-size-medium a-color-base a-text-normal']")).getText();

				String priceText = product.findElement(By.xpath(".//span[@class='a-price-whole']")).getText();

				int price = Integer.parseInt(priceText.replace(",", ""));

				if (price < lowestPrice) {
					lowestPrice = price;
					lowestMobile = name;
				}

			} catch (Exception e) {
				// Skip items without price
			}
		}

		System.out.println("Lowest Price Mobile: " + lowestMobile);
		System.out.println("Price: " + lowestPrice);

		driver.quit();
	}
}

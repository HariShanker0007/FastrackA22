package select;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Fes {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		Thread.sleep(2000);
		WebElement country = driver.findElement(By.id("select3"));
		WebElement state = driver.findElement(By.id("select5"));
		WebElement citElement = driver
				.findElement(By.xpath("//label[@for='cities']/..//select[contains(@class,'border-0')]"));

		// country
		Select sel1 = new Select(country);
		sel1.selectByValue("India");
		System.out.println(sel1.isMultiple());

		// state
		Select sel2 = new Select(state);
		sel2.selectByVisibleText("Tamil Nadu");
//		sel2.selectByIndex(3);

		// city
		Select sel3 = new Select(citElement);
		sel3.selectByIndex(12);

	}
}

package select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelect {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(2000);
		WebElement dropDown = driver.findElement(By.id("select-multiple-native"));
		Select sel = new Select(dropDown);
		sel.selectByVisibleText("Fjallraven - Foldsac...");
		sel.selectByIndex(3);
		sel.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		Thread.sleep(2000);
		sel.deselectByVisibleText("Fjallraven - Foldsac...");
		sel.deselectByIndex(3);
		sel.deselectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		Thread.sleep(2000);
		sel.selectByVisibleText("Fjallraven - Foldsac...");
		sel.selectByIndex(3);
		sel.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		Thread.sleep(2000);

		// First Selected Option
		System.out.println("First Selected Option");
		System.out.println(sel.getFirstSelectedOption().getText());
		System.out.println("====================");

		// Get Options
		List<WebElement> options = sel.getOptions();
		System.out.println("Get Options");
		for (WebElement webElement : options) {
			System.out.println(webElement.getText());
		}
		System.out.println("====================");

		// Get All Selected Options
		List<WebElement> allSeloptions = sel.getAllSelectedOptions();
		System.out.println("Get All Selected Options");
		for (WebElement webElement : allSeloptions) {
			System.out.println(webElement.getText());
		}
		System.out.println("====================");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[.='Add']")).click();

	}
}

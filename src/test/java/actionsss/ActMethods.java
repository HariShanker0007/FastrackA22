package actionsss;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActMethods {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		/*
		driver.get("https://vinothqaacademy.com/mouse-event/");
		WebElement dclick = driver.findElement(By.id("doubleBtn"));
		WebElement src = driver.findElement(By.id("dragItem"));
//		WebElement tar = driver.findElement(By.id("dropZone"));
		
		Actions act = new Actions(driver);
//		act.doubleClick(dclick).perform();
//		act.moveToElement(dclick).doubleClick().perform();
//		act.dragAndDrop(src, tar).perform();
		act.dragAndDropBy(src, 205, 0).perform();
		*/
		
	/*
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.moveByOffset(1250,25).perform(); 
		 */
		driver.get("https://demoapps.qspiders.com/ui/clickHold");
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.id("circle"));
		Actions act = new Actions(driver);
		act.clickAndHold(element).perform();
		Thread.sleep(4000);
		act.release(element).perform();
	}
}
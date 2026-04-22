package select;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Drop {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
	WebElement drop1 = driver.findElement(By.id("select3"));
	WebElement drop2 = driver.findElement(By.id("select5"));
	WebElement drop3 = driver.findElement(By.xpath("//label[.='City']/..//select[contains(@class,'duration-150')]"));
	Select sel = new Select(drop1);
	Select sel2 = new Select(drop2);
	Select sel3 = new Select(drop3);
	sel.selectByVisibleText("India");
	sel2.selectByValue("Tamil Nadu");
	sel3.selectByIndex(12);
	
	//expl
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(drop3)).click();
	
	//FLuent wait
	FluentWait wait2 = new FluentWait(driver);
	wait2.pollingEvery(Duration.ofSeconds(1));
	wait2.withTimeout(Duration.ofSeconds(15));
//	wait2.ignoreAll(NoSuchElementException);
	wait2.until(ExpectedConditions.elementToBeClickable(drop2));
}
}

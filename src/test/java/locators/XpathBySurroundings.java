package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathBySurroundings {
	public static void main(String[] args) throws Throwable{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zepto.com/?srsltid=AfmBOoqlRLIHuTxlumVcphXkhvKCFweLUL3kNXpc5d9mnIh1S9emornf");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[.='India Gate Jeera Rice | Short Grain']/../..//button[.='ADD']")).click();
	}
}

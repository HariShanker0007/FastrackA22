package prac;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import objRepo.NHomePage;

public class NetFlixHome{
	public static void main(String[] args) throws Throwable {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.netflix.com");
		NHomePage nhm= new NHomePage(driver);
		nhm.getUnTf().sendKeys("qspiders@chrom");
		Thread.sleep(2000);
		driver.navigate().refresh();
		nhm.getUnTf().sendKeys("qspiders@chrom");
	}
}

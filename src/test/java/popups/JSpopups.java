package popups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSpopups {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		/*
		//alert popup
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Alert alert = driver.switchTo().alert();
		alert.accept();
		driver.findElement(By.id("pollanswers-1")).click();
		*/
		
		/*
		//confirmation popup
		driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");
		driver.findElement(By.xpath("//td[.='Levis Shirt']/..//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//td[.='SAMSUNG Galaxy']/..//input[@type='checkbox']")).click();
		driver.findElement(By.id("deleteButton")).click();
		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getText());
		alert.accept();
		*/
		
		//prompt popup
		driver.get("https://vinothqaacademy.com/alert-and-popup/");
		driver.findElement(By.name("promptalertbox1234")).click();
		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getText());
		alert.sendKeys("No");
		alert.accept();
		
		
	}
}

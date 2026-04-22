package webeElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SizeeAndPos {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com");
		WebElement element = driver.findElement(By.xpath("//span[.='Log in']"));
		
		System.out.println("Getting Size");
		// Size
		Dimension size = element.getSize();
		System.out.println(size);
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		
		
		System.out.println("Getting Position");
		//Position
		Point location = element.getLocation();
		System.out.println(location);
		System.out.println(location.getX());
		System.out.println(location.getY());
		
		
		System.out.println("Getting Size & Position");
		//Rect
		Rectangle rect = element.getRect();
		System.out.println(rect.getDimension());
		System.out.println(rect.getHeight());
		System.out.println(rect.getWidth());
		System.out.println(rect.getPoint());
		System.out.println(rect.getX());
		System.out.println(rect.getY());
		
	}
}

package webdrivermethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://x.com/");
		Thread.sleep(2000);
//		driver.manage().window().minimize();
//		Thread.sleep(2000);
////		driver.manage().window().fullscreen();
//		Dimension size = driver.manage().window().getSize();
//		System.out.println(size);
//		System.out.println(size.getWidth());
//		System.out.println(size.getHeight());
//		driver.manage().window().setSize(new Dimension(750, 500));

		Point position = driver.manage().window().getPosition();
		System.out.println(position);
		System.out.println(position.getX());
		System.out.println(position.getY());
		driver.manage().window().setPosition(new Point(-25, -25));

	}
}

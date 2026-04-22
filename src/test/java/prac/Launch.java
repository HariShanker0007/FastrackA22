package prac;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Launch {
	public static void main(String[] args) throws Throwable {
		
		/*
		//1st
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\comprop.properties");
		
		//2nd
		Properties prop = new Properties();
		
		//3rd
		prop.load(fis);
		
		//4th
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String UN = prop.getProperty("un");
		String PW = prop.getProperty("pw");
		

		WebDriver driver = null;
		System.out.println("Enter the browser");
		
		if (BROWSER.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.get(URL);
		driver.findElement(By.name("email")).sendKeys(UN);
		*/
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		driver.switchTo().newWindow(WindowType.WINDOW);
	//	driver.get("https://www.netflix.com/in/");
		
		
	}
}

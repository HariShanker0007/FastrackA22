package screenshots;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebPageSS {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.cricbuzz.com/");
		WebElement csk = driver.findElement(By.xpath("(//div[@class='shadow rounded-md overflow-hidden'])[4]"));
		
//		//1st Step Type casting
//		TakesScreenshot ts = (TakesScreenshot)driver;
		
		//2nd step
		File temp = csk.getScreenshotAs(OutputType.FILE);
		
		//3rd
		File per= new File("./Screenshot/csk.png");
		
		//4
		FileHandler.copy(temp, per);
		
	}
}

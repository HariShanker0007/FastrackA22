package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InstaLoginPage {
	WebDriver driver = null;

	public InstaLoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "email")
	private WebElement unTf;
	
	@FindBy(name = "pass")
	private WebElement pwTf;
	
	@FindBy(xpath = "//div[@aria-label='Log in']")
	private WebElement logBtn;

	public WebElement getUnTf() {
		return unTf;
	}

	public WebElement getPwTf() {
		return pwTf;
	}

	public WebElement getLogBtn() {
		return logBtn;
	}
	
	public void toLogin(String un , String pw) {
		unTf.sendKeys(un);
		pwTf.sendKeys(pw);
		logBtn.click();
	}
	
	
}

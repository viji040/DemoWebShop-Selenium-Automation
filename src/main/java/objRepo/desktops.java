package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class desktops {

	WebDriver driver;
	
	public desktops(WebDriver driver) {
	
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText = "Build your own cheap computer")
	private WebElement cheapcom;
	
	@FindBy(linkText = "Build your own computer")
	private WebElement com2;
	
	@FindBy(linkText = "Build your own expensive computer")
	private WebElement expcom;
	
	@FindBy(linkText = "Simple Computer")
	private WebElement simcom;

	public WebElement getCheapcom() {
		return cheapcom;
	}

	public WebElement getCom2() {
		return com2;
	}

	public WebElement getExpcom() {
		return expcom;
	}

	public WebElement getSimcom() {
		return simcom;
	}
}

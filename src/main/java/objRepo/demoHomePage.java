package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class demoHomePage {
	
	WebDriver driver;

	public demoHomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(linkText = "Log in")
	private WebElement LogInLink;
	
	@FindBy(linkText = "Books")
	private WebElement bookLink;
	
	@FindBy(linkText = "Computers")
	private WebElement computerLink;
	
	@FindBy(linkText = "Desktops")
	private WebElement desktop;
	
	@FindBy(linkText = "Jewelry")
	private WebElement jewlry;
	
	@FindBy(linkText = "Log out")
	private WebElement logout;

	public WebElement getJewlry() {
		return jewlry;
	}

	public WebElement getComputerLink() {
		return computerLink;
	}

	public WebElement getLogInLink() {
		return LogInLink;  
	}

	public WebElement getBookLink() {
		return bookLink;
	}
	
	public WebElement getDesktop() {
		return desktop;
	}
	
	public WebElement getLogout() {
		return logout;
	}

}

package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genric_utils.webdriverutil;

public class jewlryPage {

	
WebDriver driver;
	
	public jewlryPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Create Your Own Jewelry")
	private WebElement jewl1;
	
	@FindBy(linkText = "Black & White Diamond Heart")
	private WebElement jewl2;

	public WebElement getJewl1() {
		return jewl1;
	}

	public WebElement getJewl2() {
		return jewl2;
	}
	
	
	
}

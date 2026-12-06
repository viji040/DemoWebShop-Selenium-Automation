package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class computerPage {
	
	WebDriver driver;
	
	public computerPage(WebDriver driver)
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);	
	}
	
	public WebElement getDesktop() {
		return desktop;
	}

	public WebElement getNotebooks() {
		return notebooks;
	}

	public WebElement getAccessories() {
		return accessories;
	}

	@FindBy(linkText = "Desktops")
	private WebElement desktop;
	
	@FindBy(linkText = "Notebooks")
	private WebElement notebooks;
	
	@FindBy(linkText = "Accessories")
	private WebElement accessories;

	
}

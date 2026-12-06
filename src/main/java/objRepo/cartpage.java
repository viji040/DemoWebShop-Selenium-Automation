
package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cartpage {
	
	WebDriver driver;
	
	public cartpage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "termsofservice")
	private WebElement agreebtn;
	
	@FindBy(xpath  = "//button[@id='checkout']")
	private WebElement checkbtn;

	
	public WebElement getAgreebtn() {
		return agreebtn;
	}

	public WebElement getCheckoutbtn() {
		return checkbtn;
	}

	public void tocart()
	{
		agreebtn.click();
		checkbtn.click();
	}

}

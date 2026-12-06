
package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class demoLoginPage {

	WebDriver driver;

	public demoLoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "Email")
	private WebElement untf; 
							

	@FindBy(id = "Password")
	private WebElement pwdtf;

	@FindBy(xpath = "//input[@value='Log in']")
	private WebElement logbtn;

	public WebElement getuntf() {
		return untf;
	}

	public WebElement getPwdtf() {
		return pwdtf;
	}

	public WebElement getLogbtn() {
		return logbtn;
	}

	public void loginDemo(String email, String pwd) {
		untf.sendKeys(email);
		pwdtf.sendKeys(pwd);
		logbtn.click();
	}

}

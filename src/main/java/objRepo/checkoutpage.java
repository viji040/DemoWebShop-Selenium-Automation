package objRepo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.bytebuddy.asm.MemberSubstitution.FieldValue;

public class checkoutpage {
	
	WebDriver driver;
	
	public checkoutpage(WebDriver driver)
	{
		this.driver=driver;
	    PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//input[@onclick=\"Billing.save()\"]")
	private WebElement continue1;
	
	@FindBy(xpath = "//input[@onclick=\"Shipping.save()\"]")
	private WebElement continue2;
	
	@FindBy(xpath = "//input[@onclick=\"ShippingMethod.save()\"]")
	private WebElement continue3;
	
	@FindBy(xpath = "//input[@onclick=\"PaymentMethod.save()\"]")
	private WebElement continue4;
	
	@FindBy(xpath = "//input[@onclick=\"PaymentInfo.save()\"]")
	private WebElement continue5;
	
	@FindBy(xpath = "//input[@onclick=\"ConfirmOrder.save()\"]")
	private WebElement confirm;
	
	@FindBy(xpath = "//input[@onclick=\"setLocation('/')\"]")
	private WebElement thankYouContinue;

	public WebElement getThankYouContinue()
	{
	    return thankYouContinue;
	}

	public WebElement getContinue1() {
		return continue1;
	}

	public WebElement getContinue2() {
		return continue2;
	}

	public WebElement getContinue3() {
		return continue3;
	}

	public WebElement getContinue4() {
		return continue4;
	}

	public WebElement getContinue5() {
		return continue5;
	}

	public WebElement getConfirm() {
		return confirm;
	}
	
	public void tocheckout()
	{
		continue1.click();
		continue2.click();
		continue3.click();
		continue4.click();
		continue5.click();
//		confirm.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		wait.until(ExpectedConditions.elementToBeClickable(confirm)).click();
	}


}

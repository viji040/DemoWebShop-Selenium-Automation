package objRepo;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class productPage {
	
	WebDriver driver;
	
	public productPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//label[@class='qty-label']/..//input[@value='Add to cart']")
	private WebElement cartbtn;
	
	@FindBy(linkText = "Shopping cart")
	private WebElement cartlink;
	
	@FindBy(xpath = "product_attribute_16_3_6_18")
	private WebElement radio1;
	
	@FindBy(xpath  = "//input[@id='product_attribute_16_3_6_19']")
	private WebElement radio2;
	
	@FindBy(xpath = "//input[@id='product_attribute_75_5_31_96']") // product_attribute_71_10_16
	private WebElement radio3;
	
	@FindBy(xpath = "//input[@id='product_attribute_71_10_16']") 
	private WebElement ip;
	

	public WebElement getIp() {
		return ip;
	}

	public WebElement getRadio2() {
		return radio2;
	}

	public WebElement getRadio3() {
		return radio3;
	}

	public WebElement getRadio1() {
		return radio1;
	}

	public WebElement getCartbtn() {
		return cartbtn;
	}

	public WebElement getCartlink() {
		return cartlink;
	}
	
	public void add2cart() throws InterruptedException
	{

		
		    cartbtn.click();

		    Thread.sleep(3000);

		    driver.navigate().refresh();

		    Thread.sleep(2000);

		    cartlink.click();
		}
		
		
		
	}



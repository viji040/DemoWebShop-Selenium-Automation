package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BooksPage {
	
	WebDriver driver;
	
	public BooksPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(linkText = "Computing and Internet")
	private WebElement comBook;
	
	@FindBy(linkText = "Copy of Computing and Internet EX")
	private WebElement copycomBook;
	
	@FindBy(linkText = "Fiction")
	private WebElement fictionBook;
	
	@FindBy(linkText = "Fiction EX")
	private WebElement ficcopyBook;
	
	@FindBy(linkText = "Health Book")
	private WebElement healthBook;
	
	@FindBy(linkText = "Science")
	private WebElement sicBook;

	public WebElement getComBook() {
		return comBook;
	}

	public WebElement getCopycomBook() {
		return copycomBook;
	}

	public WebElement getFictionBook() {
		return fictionBook;
	}

	public WebElement getFiccopyBook() {
		return ficcopyBook;
	}

	public WebElement getHealthBook() {
		return healthBook;
	}

	public WebElement getSicBook() {
		return sicBook;
	}
	
}

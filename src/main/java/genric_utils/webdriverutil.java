
package genric_utils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class webdriverutil {

	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}

	public void waitForVisibilityOfElement(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void switchToFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}

	public void switchTOFrame(WebDriver driver, String nameorid) {
		driver.switchTo().frame(nameorid);

	}

	// Method to switch to a frame using its WebElement reference
	public void switchToFrame(WebDriver driver, WebElement Framelement) {
		driver.switchTo().frame(Framelement);
	}

	// Method to select an option from a dropdown using its index
	public void select(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}

	// Method to select an option from a dropdown using its value attribute
	public void select(WebElement element, String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}

	// Method to select an option from a dropdown using its visible text
	public void select(String text, WebElement element) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
	}

	// Method to accept (click OK/Yes on) a JavaScript alert
	public void switchToAlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}

	// Method to dismiss (click Cancel/No on) a JavaScript alert
	public void switchToAlertAndDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}

	// Method to retrieve the text content from a JavaScript alert
	public String switchToAlertAndGetText(WebDriver driver) {
		String text = driver.switchTo().alert().getText();
		return text;
	}

	// Method to send keys/text to a prompt-style JavaScript alert
	public void switchToAlertAndSendkeys(WebDriver driver, String text) {
		driver.switchTo().alert().sendKeys(text);
	}

	public void mouseHoverOnWebelement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}

	public void ClickOnWebelement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).click().perform();
	}

	public void switchToWindow(WebDriver driver) {
		String parent = driver.getWindowHandle();
		Set<String> allwindowId = driver.getWindowHandles();
		allwindowId.remove(parent);
		for (String id : allwindowId) {
			driver.switchTo().window(id);
		}
	}

	public void DoubleClickOnWebelement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}

	public void RightClickOnWebelement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}

	public void passInput(WebDriver driver, WebElement element, String text) {
		Actions act = new Actions(driver);
		act.click(element).sendKeys(text).perform();
	}

//	public void takesScreenshot(WebDriver driver) throws IOException {
//		TakesScreenshot ts = (TakesScreenshot) driver;
//		File temp = ts.getScreenshotAs(OutputType.FILE);
//		File perm = new File("C:\\Users\\VIJAYALAKSHMI\\eclipse-workspace\\automation_project1\\screenshots/image.png");
//		FileHandler.copy(temp, perm);

	public void takesScreenshot(WebDriver driver, String methodName) throws IOException {

		TakesScreenshot ts = (TakesScreenshot) driver;

		File temp = ts.getScreenshotAs(OutputType.FILE);

		File perm = new File("C:\\Users\\VIJAYALAKSHMI\\eclipse-workspace\\automation_project1\\screenshots\\"
				+ methodName + ".png");

		FileHandler.copy(temp, perm);
	}

}

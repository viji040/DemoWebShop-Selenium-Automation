package basecls;

import org.testng.ITestResult;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genric_utils.proputil;
import genric_utils.webdriverutil;
import objRepo.cartpage;
import objRepo.checkoutpage;
import objRepo.demoHomePage;
import objRepo.demoLoginPage;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class baseclss {

	public WebDriver driver;

	// creating utilities
	public proputil plib = new proputil();
	public webdriverutil wlib = new webdriverutil();

	@BeforeClass
	public void beforeclass() throws Throwable {
		Reporter.log("launching the browser", true);

		String BROWSER = plib.toReadDataFromProp("browser");
		String URL = plib.toReadDataFromProp("url");

		if (BROWSER.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new FirefoxDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(URL);

	}

	@BeforeMethod
	public void beforeMethod() throws Throwable {
//		String UN = plib.toReadDataFromProp("email");
//		String PW = plib.toReadDataFromProp("pwd");
//
//		demoHomePage hp = new demoHomePage(driver);
//		hp.getLogInLink().click();
//
//		demoLoginPage lp = new demoLoginPage(driver);
//		lp.loginDemo(UN, PW);
//
//		Reporter.log("login successful", true);

		String className = getClass().getSimpleName();

		String UN = "";
		String PW = "";

		if (className.equals("Book")) {
			UN = plib.toReadDataFromProp("bookEmail");
			PW = plib.toReadDataFromProp("bookPwd");
		} else if (className.equals("computer")) {
			UN = plib.toReadDataFromProp("computerEmail");
			PW = plib.toReadDataFromProp("computerPwd");
		} else if (className.equals("jewlrry")) {
			UN = plib.toReadDataFromProp("jewelEmail");
			PW = plib.toReadDataFromProp("jewelPwd");
		}

		demoHomePage hp = new demoHomePage(driver);
		hp.getLogInLink().click();

		demoLoginPage lp = new demoLoginPage(driver);
		lp.loginDemo(UN, PW);

		Reporter.log("Login successful with " + className, true);
	}

	@AfterMethod

	public void aftermethod(ITestResult result) throws Throwable {
		cartpage cp = new cartpage(driver);
		cp.tocart();

		checkoutpage checkp = new checkoutpage(driver);
//		checkp.tocheckout();
//
//		Reporter.log("Order placed successfully", true);
//
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//
		String methodName = result.getMethod().getMethodName();
//
//		wlib.takesScreenshot(driver, methodName);
//
//		// Click Thank You page Continue
//		checkp.getThankYouContinue().click();
		
		checkp.tocheckout();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		wait.until(ExpectedConditions.visibilityOf(checkp.getThankYouContinue()));

		wlib.takesScreenshot(driver, methodName);

		checkp.getThankYouContinue().click();

		// Wait for homepage
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

		demoHomePage hp = new demoHomePage(driver);

		wait1.until(ExpectedConditions.visibilityOf(hp.getLogout()));

		// Logout
		hp.getLogout().click();

		wait1.until(ExpectedConditions.visibilityOf(hp.getLogInLink()));

		Reporter.log("Logout successfully", true);
	}

	@AfterClass
	public void aftercls() {
		Reporter.log("closing browser", true);
		driver.quit();

	}

}

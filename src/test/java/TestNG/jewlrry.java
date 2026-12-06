package TestNG;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import basecls.baseclss;
import genric_utils.proputil;
import genric_utils.webdriverutil;
import objRepo.cartpage;
import objRepo.checkoutpage;
import objRepo.demoHomePage;
import objRepo.demoLoginPage;
import objRepo.jewlryPage;
import objRepo.productPage;

public class jewlrry extends baseclss {

	@Test
	public void jewl1() throws IOException, InterruptedException {

		demoHomePage hp = new demoHomePage(driver);

		hp.getJewlry().click();

		jewlryPage jw = new jewlryPage(driver);
		jw.getJewl1().click();

		productPage pp = new productPage(driver);
		
		pp.getIp().sendKeys("40");
		
		pp.add2cart();
	}

	@Test
	public void jewl2() throws IOException, InterruptedException {

		demoHomePage hp = new demoHomePage(driver);

		hp.getJewlry().click();

		jewlryPage jw = new jewlryPage(driver);
		jw.getJewl2().click();

		productPage pp = new productPage(driver);
		pp.add2cart();

	}
}

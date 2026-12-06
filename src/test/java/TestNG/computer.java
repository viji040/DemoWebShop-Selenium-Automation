package TestNG;

import org.testng.annotations.Test;

import basecls.baseclss;

import objRepo.computerPage;
import objRepo.demoHomePage;

import objRepo.desktops;
import objRepo.productPage;

public class computer extends baseclss {

	@Test
	public void cheapcom() throws Throwable {

		demoHomePage hp = new demoHomePage(driver);

		hp.getComputerLink().click();

		computerPage com = new computerPage(driver);
		com.getDesktop().click();

		desktops desk = new desktops(driver);
		desk.getCheapcom().click();

		productPage pp = new productPage(driver);
		pp.getRadio1();

		pp.add2cart();

	}

	@Test
	public void com2() throws Throwable {

		demoHomePage hp = new demoHomePage(driver);

		hp.getComputerLink().click();

		computerPage com = new computerPage(driver);
		com.getDesktop().click();

		desktops desk = new desktops(driver);
		desk.getCom2().click();

		productPage pp = new productPage(driver);

		pp.getRadio2().click();
		pp.add2cart();

	}

	@Test
	public void expcom() throws Throwable {

		demoHomePage hp = new demoHomePage(driver);

		hp.getComputerLink().click();

		computerPage com = new computerPage(driver);
		com.getDesktop().click();

		desktops desk = new desktops(driver);
		desk.getExpcom().click();

		productPage pp = new productPage(driver);
		pp.add2cart();

	}

	@Test
	public void simcom() throws Throwable {

		demoHomePage hp = new demoHomePage(driver);

		hp.getComputerLink().click();

		computerPage com = new computerPage(driver);
		com.getDesktop().click();

		desktops desk = new desktops(driver);
		desk.getSimcom().click();

		productPage pp = new productPage(driver);
		pp.getRadio3().click();
		pp.add2cart();

	}
}

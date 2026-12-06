package TestNG;

import org.testng.annotations.Test;

import basecls.baseclss;

import objRepo.BooksPage;

import objRepo.demoHomePage;

import objRepo.productPage;

public class Book extends baseclss {

	@Test
	public void comBook() throws Throwable {

		demoHomePage hp = new demoHomePage(driver);

		hp.getBookLink().click();

		BooksPage bp = new BooksPage(driver);
		bp.getComBook().click();

		productPage pp = new productPage(driver);
		pp.add2cart();
	}

	@Test
	public void fictionBook() throws Throwable {

		demoHomePage hp = new demoHomePage(driver);

		hp.getBookLink().click();

		BooksPage bp = new BooksPage(driver);
		bp.getFictionBook().click();

		productPage pp = new productPage(driver);
		pp.add2cart();

	}

	@Test
	public void healthBook() throws Throwable {

		demoHomePage hp = new demoHomePage(driver);

		hp.getBookLink().click();

		BooksPage bp = new BooksPage(driver);
		bp.getHealthBook().click();

		productPage pp = new productPage(driver);
		pp.add2cart();

	}
}

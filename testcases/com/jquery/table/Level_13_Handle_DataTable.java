package com.jquery.table;

import org.testng.annotations.Test;
import commons.BaseTest;
import pageObjects.jquery.HomePageObject;
import pageObjects.jquery.PageGeneratorManager;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class Level_13_Handle_DataTable extends BaseTest {
	WebDriver driver;
	HomePageObject homePage;

	@Parameters({ "browser", "url" })
	@BeforeClass
	public void beforeClass(String browserName, String url) {
		driver = getBrowserDriver(browserName, url);
		homePage = PageGeneratorManager.getHomePage(driver);
	}

	public void TC_01_Search() {
		//Search data on table
		homePage.inputToColumnTextboxByName("Females", "283821");
		homePage.sleepInSec(2);
		homePage.inputToColumnTextboxByName("Males", "756");
		homePage.sleepInSec(2);
		homePage.inputToColumnTextboxByName("Country", "Argentina");
		homePage.sleepInSec(2);
		homePage.inputToColumnTextboxByName("Total", "687522");
		homePage.sleepInSec(2);
	}

	public void TC_02_Paging() {
		homePage.clickToPageNumber("10");
		homePage.sleepInSec(2);
		Assert.assertTrue(homePage.isPageActiveByNumber("10"));
		
		homePage.clickToPageNumber("13");
		homePage.sleepInSec(2);
		Assert.assertTrue(homePage.isPageActiveByNumber("13"));
	}
	
	public void TC_03_Verify_Data() {
		Assert.assertTrue(homePage.isRowValueDisplayed("24128","Albania","25266","49397"));
		Assert.assertTrue(homePage.isRowValueDisplayed("338282","Argentina","349238","687522"));
	}
	
	@Test
	public void TC_04_Icon_Button() {
		homePage.clickToRowActionByCountryName("AFRICA", "remove");
		homePage.clickToRowActionByCountryName("Albania", "remove");
		
		homePage.refreshCurrentPage(driver);
		homePage.clickToRowActionByCountryName("Argentina", "edit");
		homePage.refreshCurrentPage(driver);
		homePage.clickToRowActionByCountryName("Aruba", "edit");
		
	}
	@AfterClass
	public void afterClass() {
		closeBrowser();
	}

}

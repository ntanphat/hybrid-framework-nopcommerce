package javaBasic;

import org.testng.annotations.Test;

public class Topic_04_Rest_Parameter {
	String addressLink = "//div[@class='side-2']//a[text()='Addresses']";
	String orderLink = "//div[@class='side-2']//a[text()='Orders']";
	String sidebarLink = "//div[@class='side-2']//a[text()='%s']";
	String dynamicLink = "//div[@class='%s']//a[text()='%s']";

	@Test
	public void TC_01_Rest_Param() {
		clickToElement(addressLink);
		clickToElement(orderLink);
		
		clickToElement(sidebarLink, "Customer info");
		clickToElement(dynamicLink, "side-2", "Customer info");
	}
	
	/*
	public void clickToElement(String localtorValue) {
		System.out.println("Click to: " + localtorValue);
	}
	
	public void clickToElement(String localtorValue, String pageName) {
		System.out.println(localtorValue);
		localtorValue = String.format(localtorValue, pageName);
		System.out.println("Click to: " + localtorValue);
	}
	
	public void clickToElement(String localtorValue, String pageType, String pageName) {
		System.out.println(localtorValue);
		localtorValue = String.format(localtorValue, pageType, pageName);
		System.out.println("Click to: " + localtorValue);
	}
	*/
	
	//Var Arguments = Rest Parameter, apply for 1-n params
	public void clickToElement(String localtorValue, String... values) { //String[]
		System.out.println(localtorValue);
		localtorValue = String.format(localtorValue, (Object[])values);
		System.out.println("Click to: " + localtorValue);
	}

}

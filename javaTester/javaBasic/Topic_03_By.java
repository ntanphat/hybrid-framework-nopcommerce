package javaBasic;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Topic_03_By {

	@Test
	public void TC_01_Locator_Lower_Case() {
		String s = "xpath=//input[@id='name']";
		Assert.assertEquals(getByLocator(s), By.xpath("//input[@id='name']"));
	}

	@Test
	public void TC_02_Locator_Camel_Case() {
		String s = "Xpath=//input[@id='name']";
		Assert.assertEquals(getByLocator(s), By.xpath("//input[@id='name']"));
	}

	@Test
	public void TC_03_Locator_Upper_Case() {
		String s = "XPATH=//input[@id='name']";
		Assert.assertEquals(getByLocator(s), By.xpath("//input[@id='name']"));
	}
	
	@Test
	public void TC_04_Invalid_Locator() {
		String s = "classname=name";
		Assert.assertEquals(getByLocator(s), By.className("name"));
	}

	public static By getByLocator(String locatorType) {
		By by = null;
		if (locatorType.startsWith("xpath=") || locatorType.startsWith("XPath=") || locatorType.startsWith("Xpath=")
				|| locatorType.startsWith("XPATH=")) {
			by = By.xpath(locatorType.substring(6));
		} else if (locatorType.startsWith("css=") || locatorType.startsWith("Css=") || locatorType.startsWith("CSS=")) {
			by = By.cssSelector(locatorType.substring(4));
		} else if (locatorType.startsWith("id=") || locatorType.startsWith("Id=") || locatorType.startsWith("ID=")) {
			by = By.id(locatorType.substring(3));
		} else if (locatorType.startsWith("name=") || locatorType.startsWith("Name=") || locatorType.startsWith("NAME=")) {
			by = By.name(locatorType.substring(5));
		} else if (locatorType.startsWith("class=") || locatorType.startsWith("Class=") || locatorType.startsWith("CLASS=")) {
			by = By.className(locatorType.substring(6));
		} else if (locatorType.startsWith("tagname=") || locatorType.startsWith("Tagname=") || locatorType.startsWith("TAGNAME=")
				|| locatorType.startsWith("TagName=")) {
			by = By.tagName(locatorType.substring(8));
		} else {
			throw new RuntimeException("Locator type is invalid.");
		}
		return by;
	}
}

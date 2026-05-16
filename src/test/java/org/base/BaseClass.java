package org.base;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BaseClass {

		public static WebDriver driver;
		public static Actions a;
		
		public static void launchBrowser() {
			driver=new ChromeDriver();
		}
		public static void loadUrl(String url) {
			driver.get(url);
		}
		public static void toMaximize() {
			driver.manage().window().maximize();
		}
		public static void toTitle() {
			String title= driver.getTitle();
			System.out.println(title);
		}
		public static void toCurrentUrl() {
			String currenturl= driver.getCurrentUrl();
			System.out.println(currenturl);
		}
		public static void fill(WebElement element, String userText) {
			element.sendKeys(userText);
		}
		public static void toClick(WebElement element) {
			element.click();
		}
		public static void toQuit() {
			driver.quit();
		}
		public static void toAttribute(WebElement element) {
			String attribute= element.getAttribute("value");
			System.out.println(attribute);
		}
		public static void toText(WebElement element) {
			String text= element.getText();
			System.out.println(text);
		}
		public static void toMoveToElement(WebElement element) {
			a=new Actions(driver);
			a.moveToElement(element).perform();
		}
		public static void toDragAndDrop(WebElement source, WebElement dest) {
	        a.dragAndDrop(source, dest).perform();
		}
		public static void toEnter() throws AWTException{
			Robot r= new Robot();
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);
		}
	}
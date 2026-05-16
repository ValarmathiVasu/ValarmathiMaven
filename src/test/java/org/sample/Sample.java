package org.sample;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Sample extends BaseClass {
	
	public static void main(String[] args) throws InterruptedException {
		launchBrowser();
		loadUrl("https://omrbranch.com/");
		toMaximize();
		toTitle();
		toCurrentUrl();
		WebElement email = driver.findElement(By.id("email"));
		fill(email, "greens@tech");
		WebElement pass = driver.findElement(By.id("pass"));
		fill(pass, "greens@123");
		WebElement login = driver.findElement(By.xpath("//button[text()='Login']"));
		toClick(login);
		Thread.sleep(3000);
		toQuit();
		}
}
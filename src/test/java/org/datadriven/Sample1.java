package org.datadriven;

import java.io.IOException;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Sample1 extends BaseClass {

	public static void main(String[] args) throws IOException {
		
		launchBrowser();
		loadUrl("https://omrbranch.com/");
		toMaximize();
		toTitle();
		toCurrentUrl();
		
		WebElement email = driver.findElement(By.id("email"));
		fill(email, excelRead("Sheet1",0,0));
		WebElement pass = driver.findElement(By.id("pass"));
		fill(pass, excelRead("Sheet1",0,1));
		
		WebElement login = driver.findElement(By.xpath("//button[@type='submit'])[1]"));
		toClick(login);
		toQuit();
		}
}

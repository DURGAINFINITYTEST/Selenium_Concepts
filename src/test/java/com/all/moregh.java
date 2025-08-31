package com.all;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class moregh {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/");

	List<WebElement> ele=	driver.findElements(By.xpath("//table[@id='customers']/tbody/tr/th"));
	
	for(WebElement oneByOne:ele) {
		
		System.out.println(oneByOne.getText());
		
	}

	}

}

package com.all;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Invocation {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://earnkaro.com/");
		driver.findElement(By.id("link_signin")).click();

		driver.findElement(By.id("uname")).sendKeys("9390264764");
		driver.findElement(By.cssSelector(".wl_link_c.wlCompany")).click();
		driver.findElement(By.id("linkUnHomeHIW")).click();
		driver.findElement(By.xpath("//span[text()='Tips & Tricks']")).click();

		driver.quit();

	}
}

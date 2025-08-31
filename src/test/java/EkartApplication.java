import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EkartApplication {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");

		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("UCB Shirts" + Keys.ENTER);
		WebElement lowToHigh = driver.findElement(By.xpath("//div[text()='Price -- Low to High']"));
		lowToHigh.click();

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].style.border='3px solid red';", lowToHigh);
		WebElement sizeEle = driver.findElement(By.xpath("//div[text()='Size']"));
		js.executeScript("alert('Test Alert from Selenium!');");

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", sizeEle);
		Thread.sleep(1000);
		sizeEle.click();

		driver.findElement(By.xpath("//div[@class='ewzVkT _3DvUAf']//div[text()='L']")).click();

		WebElement colorEle = driver.findElement(By.xpath("//div[text()='Color']"));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});", colorEle);
		Thread.sleep(1000);
		colorEle.click();

		List<WebElement> list = driver.findElements(By.xpath("//div[@class='SDsN9S'] [1]/div[1]/div"));
		for (WebElement ele : list) {
			String color = ele.getText();
			if (color.equalsIgnoreCase("Black")) {
				ele.click();
				break;
			}
		}

		System.out.println("success");
	}
}

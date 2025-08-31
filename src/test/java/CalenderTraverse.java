import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CalenderTraverse {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.abhibus.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		driver.findElement(By.xpath("//input[@placeholder='Leaving From']")).sendKeys("Narsa");
		Thread.sleep(3000);

		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[contains(@class,'station-body')]/div/div[1]")));

		List<WebElement> leaveingFrom = driver
				.findElements(By.xpath("//div[contains(@class,'station-body')]/div/div[1]"));

		boolean foundFrom = false;
		for (WebElement one : leaveingFrom) {
			String name = one.getText();
			System.out.println(name); // For debugging, see what options appear
			if (name.equalsIgnoreCase("Narsapuram")) {
				one.click();
				System.out.println("Fine - NARSAPURAM selected");
				foundFrom = true;
				break;
			}
		}

		if (!foundFrom) {
			System.out.println("NARSAPURAM not found in suggestions.");
		}

		driver.findElement(By.xpath("//input[@placeholder='Going To']")).sendKeys("kph");
		Thread.sleep(3000);

		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//div[contains(@class,'station-body')]/div/div[1]")));

		List<WebElement> goingTo = driver.findElements(By.xpath("//div[contains(@class,'station-body')]/div/div[1]"));

		boolean foundTo = false;
		for (WebElement one : goingTo) {
			String name = one.getText();
			System.out.println(name); // For debugging, see what options appear
			if (name.equalsIgnoreCase("KPHB")) {
				one.click();
				System.out.println("Fine - KPHB selected");
				foundTo = true;
				break;
			}
		}

		if (!foundTo) {
			System.out.println("KPHB not found in suggestions.");
		}

		driver.findElement(By.xpath("//input[@placeholder='Onward Journey Date']")).click();

		WebElement MonthAndYear = driver
				.findElement(By.xpath("//div[@class='container month light neutral text ']/div[2]"));

		WebElement clickNext = driver.findElement(By.cssSelector(".calender-month-change"));

		while (!MonthAndYear.getText().contains("Aug")) {

			clickNext.click();
		}
		List<WebElement> listOfDates = driver
				.findElements(By.xpath("//a[@class='btn  light text neutral sm rounded-md inactive button']"));

		for (WebElement one : listOfDates) {
			if (one.getText().equalsIgnoreCase("13")) {
				one.click();
				break;

			}
		}

	}
}

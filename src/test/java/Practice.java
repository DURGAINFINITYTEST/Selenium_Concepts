import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.asserts.SoftAssert;

public class Practice {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.abhibus.com/");

		WebElement ele = driver.findElement(By.id("abhibus-logo"));
		SoftAssert a = new SoftAssert();
		a.assertEquals(2, 5);

		System.out.println(ele.getSize().getHeight());
		System.out.println(ele.getSize().getWidth());
		System.out.println(ele.getRect().getDimension().getWidth());

		File src = ele.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("C:\\Users\\katak\\eclipse-selenium\\SeleniumConcepts\\images\\logo.png"));

		WebElement suuportele = driver.findElement(By.id("track-link"));
		driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(suuportele)).click();

	}

}

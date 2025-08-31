import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenAllLinks {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://earnkaro.com/");

		List<String> listObj = new ArrayList<String>();

		List<WebElement> list = driver.findElements(By.xpath("//div[@class='footer_m']/div[3]/ul/li/a"));

		for (WebElement one : list) {
			String link = one.getAttribute("href");
			listObj.add(link);
			OpenAllLinks open=new OpenAllLinks();
			listObj.parallelStream().forEach(e -> {
				try {
					open.getMethod(e);
				} catch (Exception e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			});

		}

	}
	

	public void getMethod(String url) throws Exception, Exception {
		HttpURLConnection http = (HttpURLConnection) new URL(url).openConnection();
		http.connect();
		int respCode = http.getResponseCode();
		if (respCode > 400) {
			System.out.println(respCode + url);

		}
	}

}
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class linkedin {


	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.google.com");
		WebElement searchbar = driver.findElement(By.xpath("//textarea[@name=\"q\"]"));
		searchbar.click();
		searchbar.sendKeys("Ganesh Tekale SDE 2 BDO India Technology Solutions Pvt Ltd",Keys.ENTER);

		WebElement linkedinprofile = driver.findElement(By.xpath("(//h3[@class=\"LC20lb MBeuO DKV0Md\"])[1]"));

		linkedinprofile.click();
		driver.getTitle();

	}

}

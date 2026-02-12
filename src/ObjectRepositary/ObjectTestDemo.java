package ObjectRepositary;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import utility.ConfigFileReader;

public class ObjectTestDemo {

	@Test
	public void ConfigRead() throws Exception {
		
		ConfigFileReader config = new ConfigFileReader();
		
		System.setProperty("webdriver.chromedriver", config.getChromePath());
		WebDriver driver = new ChromeDriver();
		
		driver.get(config.getAppURL());
		driver.manage().window().maximize();
		driver.findElement(By.id(config.UName())).sendKeys("standard_user");
		driver.findElement(By.id(config.PWord())).sendKeys("secret_sauce");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath(config.SignButton())).click();
		
		driver.quit();
		
	}
}
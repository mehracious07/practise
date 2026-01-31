package Alerts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseActions {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.saucedemo.com/");
		Actions act = new Actions(driver);
		WebElement userNameInput= driver.findElement(By.xpath("//input[@id='user-name']"));
		WebElement passwordInput= driver.findElement(By.xpath("//input[@id='password']"));
		WebElement LoginButton= driver.findElement(By.xpath("//input[@id='login-button']"));
		
		act.moveToElement(userNameInput)
		.click()
		.sendKeys("standard_user")
		.build()
		.perform();
		
		act.moveToElement(passwordInput)
		.click()
		.sendKeys("secret_sauce")
		.build()
		.perform();

		
		act.doubleClick(LoginButton).perform();
		
	}

}

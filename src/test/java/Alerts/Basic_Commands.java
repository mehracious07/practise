package Alerts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Basic_Commands {
public static void main(String[]args) throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
	List<WebElement> radioButtons=driver.findElements(By.xpath("//input[@name='radioButton']"));
	for(WebElement e:radioButtons) {
		if(e.getAttribute("value").equals("radio2")) {
			e.click();
		}
	}
	
	Thread.sleep(2000);
	
	WebElement dropDown=driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
	Select select = new Select(dropDown);
    select.selectByContainsVisibleText("Option2");
}
}

package Alerts;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Alerteg {
	
public static void main(String[]Args) throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	WebDriver driver= new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	driver.manage().window().maximize();

	
  WebElement jsAlertButton=	driver.findElement(By.xpath("//button[@onclick='jsAlert()']"));
  jsAlertButton.click();
  driver.switchTo().alert().accept();
  Thread.sleep(5000);

  driver.findElement(By.xpath("//button[contains(@onclick,'jsConfirm()')]")).click();
  Thread.sleep(5000);
  driver.switchTo().alert().accept();

  driver.findElement(By.xpath("//button[contains(text(),'Click for JS Prompt')]")).click();
  Alert alert=driver.switchTo().alert();
  System.out.println(alert.getText());
  Thread.sleep(2000);
  alert.sendKeys("Sanjay Singh Mehara");
  Thread.sleep(2000);
  alert.accept();
	driver.quit();
}

}

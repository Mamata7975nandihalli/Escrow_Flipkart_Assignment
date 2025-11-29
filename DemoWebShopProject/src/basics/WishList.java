package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WishList {
	
public static void main(String[] args) throws InterruptedException {
	ChromeOptions opt=new ChromeOptions();
	opt.addArguments("--incognito");
	
	WebDriver driver = new ChromeDriver(opt);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.linkText("Log in")).click();

	driver.findElement(By.id("Email")).sendKeys("admin123@email.com");
	driver.findElement(By.id("Password")).sendKeys("12345678");
	Thread.sleep(2000);
	
	
}

}

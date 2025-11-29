package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AddToCart {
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

		driver.findElement(By.xpath("//div[@class='master-wrapper-main']//a[contains(text(),'Books')]")).click();

		

		driver.findElement(By.linkText("Fiction")).click();

		driver.findElement(By.xpath("//div[@class='overview']//input[@value='Add to cart']")).click();

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,-100);");

		 driver.findElement(By.partialLinkText("Shopping cart")).click();

		driver.findElement(By.name("removefromcart")).click();
		
		driver.findElement(By.className("update-cart-button")).click();
		
		driver.findElement(By.partialLinkText("Log out")).click();
		
		driver.quit();
	}
}

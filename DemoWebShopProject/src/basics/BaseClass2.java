package basics;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import generic.FileLib;
import pom.BooksPage;
import pom.DashBoardPage;
import pom.HomePage;
import pom.LoginPage;
import pom.ShoppingPage;

public class BaseClass2 {
	
	public static WebDriver driver;
	
	public DashBoardPage dbp = new DashBoardPage(driver);
	public LoginPage lp = new LoginPage(driver);
	public HomePage hp=new HomePage(driver);
	public FileLib fi=new FileLib();
	public BooksPage books = new BooksPage(driver);
	public ShoppingPage sp=new ShoppingPage(driver);
	
	@BeforeTest

	public void launchBrowser() throws IOException {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--incognito");

		driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		driver.get(fi.readPropertiesData("url"));
		
	}

	
	@BeforeMethod
	public void logIn() throws IOException {
		dbp.setLoginLink();
		
		String un = fi.readPropertiesData("un");
		String pwd = fi.readPropertiesData("pwd");
		
		lp.setLogin(un, pwd);
	}

	
	@AfterMethod
	public void logOut() {
		hp.setLogoutLink();
	}

	@AfterTest
	public void closeBrowser() {
		driver.quit();
	}
}

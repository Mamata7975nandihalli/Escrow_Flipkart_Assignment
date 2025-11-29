package generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pom.ApparelAndShoesPage;
import pom.BooksPage;
import pom.DashBoardPage;
import pom.HomePage;
import pom.LoginPage;
import pom.ShoppingPage;
import pom.WishListpage;

public class BaseClass {
	public static WebDriver driver;

	public FileLib fi = new FileLib();
	
	
	@BeforeTest
	public void openBrowser() throws IOException {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--incognito");
		driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get(fi.readPropertiesData("url"));

	}

	@BeforeMethod
	public void login() throws IOException {
		DashBoardPage dbp = new DashBoardPage(driver);

		dbp.setLoginLink();

		LoginPage lp = new LoginPage(driver);

		String un = fi.readPropertiesData("un");
		String pwd = fi.readPropertiesData("pwd");

		lp.setLogin(un, pwd);
	}

	@AfterMethod
	public void logout() {
		HomePage hp = new HomePage(driver);
		hp.setLogoutLink();

	}

	@AfterTest
	public void closeBrowser() {
		driver.quit();
	}
}

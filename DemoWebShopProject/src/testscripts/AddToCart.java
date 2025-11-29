package testscripts;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic.BaseClass;
import pom.BooksPage;
import pom.HomePage;
import pom.ShoppingPage;

@Listeners(generic.ListenerImplementaion.class)
public class AddToCart extends BaseClass {
	
	@Test
	public void addToCart() {
		HomePage hp=new HomePage(driver);
		hp.setBooksLink();
		
		BooksPage books=new BooksPage(driver);
		books.setFictionBookLink();
		books.setBookaddToCart();
		
		hp.setShoppingCart();
		
	
		ShoppingPage sp=new ShoppingPage(driver);
		sp.setRemoveItem();
		
		
	}
}

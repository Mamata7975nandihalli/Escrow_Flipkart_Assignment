package testscripts;

import org.testng.annotations.Test;

import generic.BaseClass;
import pom.ApparelAndShoesPage;
import pom.HomePage;
import pom.ShoppingPage;
import pom.WishListpage;

public class WishList extends BaseClass{
	
	@Test
public void wishlist() {
	HomePage hp = new HomePage(driver);
	hp.setApparelAndShoesLink();
	
	ApparelAndShoesPage asp=new ApparelAndShoesPage(driver);
	asp.getSneakers().click();
	asp.getShoeAddToWishlist().click();
	
	hp.setWishlistLink();
	
	WishListpage wlp=new WishListpage(driver);
	wlp.setWishlistATCcheckbox();
	wlp.setWishListATC();
	
	hp.setShoppingCart();
	
	ShoppingPage sp = new ShoppingPage(driver);
	sp.setRemoveItem();
	
}
}

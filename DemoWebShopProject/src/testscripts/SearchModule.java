package testscripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import generic.BaseClass;
import generic.FileLib;
import pom.HomePage;

public class SearchModule extends BaseClass {

	/*
	 * @Test(dataProvider = "data",dataProviderClass =
	 * generic.SearchDataProvider.class) public void searchTest(String values) {
	 * HomePage hp=new HomePage(driver); hp.setSearchtbx(values); }
	 */

	@Test
	public void searchTest() throws EncryptedDocumentException, IOException {
		FileLib fi = new FileLib();
		int lastrow = fi.rowLength("./testdata/searchdata.xlsx", "data");
		int lastcell = fi.cellLength("./testdata/searchdata.xlsx", "data");

		HomePage hp = new HomePage(driver);

		for (int i = 0; i < lastrow; i++) {
			String value = fi.readExcelData("./testdata/searchdata.xlsx", "data", i, 0);

			hp.setSearchtbx(value);
		}
	}
}

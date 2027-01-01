package AndroidAutomation_TestScripts;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Android.PageObjectModel.CartPage;
import Android.PageObjectModel.ProductCataloguePage;
import TestUtils.BaseTest;

public class eCommerceTestCase_2  extends BaseTest{

	@BeforeMethod(alwaysRun=true)
	public void returnToForm() {
		formPage.setActivity();
	}

	@Test(dataProvider = "getData", groups= {"smoke"})
	public void HybridMobileAutomation(HashMap<String,String> Input) throws InterruptedException {

		formPage.setNameField(Input.get("name"));
		formPage.setGender(Input.get("gender"));
		formPage.setCountry(Input.get("country"));
		ProductCataloguePage ProductCatalogue=formPage.clickShopButton();

		ProductCatalogue.addItemToCartByIndex(0);
		ProductCatalogue.addItemToCartByIndex(0);
		CartPage CartPage=ProductCatalogue.goToCartPage();

		double totalSum=CartPage.getProductSum();
		double displayFormattedSum=CartPage.getTotalAmountDisplayed();
		Assert.assertEquals(totalSum,displayFormattedSum);
		CartPage.acceptTermsConditions();
		CartPage.submitOrder();

	}


	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonData(System.getProperty("user.dir")+ "//src//test//java//TestData//eCommerce.json");
		return new Object [][] {{data.get(0)},{data.get(1)}};
	}





}

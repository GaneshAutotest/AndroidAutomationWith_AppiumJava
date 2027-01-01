package AndroidAutomation_TestScripts;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import TestUtils.BaseTest;

public class eCommerceTestCase_1  extends BaseTest{

	@BeforeMethod
	public void preSetUp() {
		formPage.setActivity();
	}

	@Test
	public void AddToCartOperationErrorValidation() throws InterruptedException {

		formPage.setGender("male");
		formPage.setCountry("Armenia");
		formPage.clickShopButton();
		String ToastMessage=formPage.getToastMessageHeader("name");
		Assert.assertEquals(ToastMessage, "Please enter your name");

	}

	@Test
	public void AddToCartOperationPossitiveValidation() throws InterruptedException {
		formPage.setNameField("Veda");
		formPage.setGender("female");
		formPage.setCountry("Armenia");
		formPage.clickShopButton();	
		Assert.assertTrue(formPage.getToastMessages()<1);

	}





}

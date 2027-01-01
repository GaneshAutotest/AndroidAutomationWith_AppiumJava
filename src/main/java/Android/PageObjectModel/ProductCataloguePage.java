package Android.PageObjectModel;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import Android.Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductCataloguePage extends AndroidActions{

	AndroidDriver driver;
	
	public ProductCataloguePage(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		
	}
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='ADD TO CART']")
	private List<WebElement> AddToCartButton;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
	private WebElement cartIcon;
	
	
	
	public void addItemToCartByIndex(int Index) {
		AddToCartButton.get(Index).click();
		
	}
	
	public CartPage goToCartPage() throws InterruptedException {
		cartIcon.click();
		Thread.sleep(2000);
		return new CartPage(driver);
	}
	
	
	
	
	
	
	
	
	
	
	
}

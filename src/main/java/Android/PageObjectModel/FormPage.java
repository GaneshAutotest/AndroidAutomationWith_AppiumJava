package Android.PageObjectModel;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import Android.Utils.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage extends AndroidActions{

	AndroidDriver driver;
	
	public FormPage(AndroidDriver driver){
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement nameField;
	
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Female']")
	private WebElement femaleGender;
	
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Male']")
	private WebElement maleGender;
	
	@AndroidFindBy(id="android:id/text1")
	private WebElement countryDropdown;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='India']")
	private WebElement selectCountry;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	private WebElement shopButton;
	
	
	@AndroidFindBy(xpath="(//android.widget.Toast)[1]")
	private WebElement ToastMessage;
	
	@AndroidFindBy(xpath="(//android.widget.Toast)[1]")
	private List<WebElement> ToastMessage1;
	
	
	public int getToastMessages() {
		
		return ToastMessage1.size();
	}
	
	
	public void setActivity() {
	    String appId = "com.androidsample.generalstore";
	    driver.terminateApp(appId);
	    driver.activateApp(appId);
	   
	}
	
	
	public String getToastMessageHeader(String attributeName) {
		return  ToastMessage.getAttribute(attributeName);
		}
	
	
	
	
	public void setNameField(String name) {
		nameField.sendKeys(name);
		driver.hideKeyboard();
	}
	
	
	public void setGender(String gender) {
		
		if(gender.contentEquals("Female")) {
			femaleGender.click();
		}else {
			maleGender.click();
		}
		
	}
	
	
	public void setCountry(String CountryName) {
		countryDropdown.click();
		scrollGesture(CountryName);
		driver.findElement(By.xpath("//android.widget.TextView[@text='"+CountryName+"']")).click();
	}
	
	public ProductCataloguePage clickShopButton() {
		shopButton.click(); 
		return new ProductCataloguePage(driver);
	}
	
}

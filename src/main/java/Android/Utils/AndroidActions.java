package Android.Utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class AndroidActions extends AppiumUtils{
 
	AndroidDriver driver;
	
	public AndroidActions(AndroidDriver driver) {
		this.driver=driver;
	}
	
public void LongClickGesture(WebElement Element) {
		
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
				ImmutableMap.of(
						"elementId", ((RemoteWebElement) Element).getId(),
						"duration", 2000
						)
				);
	}

	public void scrollGesture(String elementText) {

	    driver.findElement(AppiumBy.androidUIAutomator(
	    "new UiScrollable(new UiSelector()).scrollIntoView(text(\""+ elementText + "\"));"
	        
	    ));
	    
	}
	
	public void swipeGesture(WebElement SwipeElement,String Direction) {
		
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
			    "elementId",((RemoteWebElement)SwipeElement).getId(),
			    "direction", Direction,
			    "percent", 0.75
			));

		
	}
	
	public void DragAndDropGesture(WebElement Source,int EndX,int EndY) {
		
		((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement) Source).getId(),
			    "endX", EndX,
			    "endY", EndY
			));

	}
	
	public void ClickGesture(int X, int Y ) {
		
		((JavascriptExecutor) driver).executeScript(
			    "mobile: clickGesture",
			    ImmutableMap.of(
			        "x", X,
			        "y", Y
			    )
			);

	}
	

	
	
	
	
	
	
}

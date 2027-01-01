package Android.Utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class AppiumUtils{

	public AppiumDriverLocalService server;


	public double  getFormattedAmount(String Amount) {
		return Double.parseDouble( Amount.substring(1));
	}

	public void waitForElementToAppear(WebElement element, AppiumDriver driver) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.attributeContains((element), "text", "Cart"));
	}

	public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {
		// Convert the JSON file content to a string.
		String jsonContent = FileUtils.readFileToString(new File(jsonFilePath),StandardCharsets.UTF_8);

		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,new TypeReference<List<HashMap<String, String>>>() {});

		return data;
	}


	public AppiumDriverLocalService startAppiumServer(String ipAddress,int  port) {

		//start appium server
		server=new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\ACER\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress(ipAddress).usingPort(port).withArgument(GeneralServerFlag.ALLOW_INSECURE,"uiautomator2:chromedriver_autodownload").build();
		server.start();
		return server;
	}


//	public String getScrenshotPath(String testCaseName,AppiumDriver driver) throws IOException {
//		File source=driver.getScreenshotAs(OutputType.FILE);
//		String DestinaltionFilePath=System.getProperty("user.dir")+"//reports"+testCaseName+".png";
//		FileUtils.copyFile(source, new File(DestinaltionFilePath));
//
//		return DestinaltionFilePath;
//
//	}


	public String getScreenshotPath(String testCaseName, AppiumDriver driver)
	        throws IOException {

	    Path screenshotDir = Path.of(
	        System.getProperty("user.dir"), "reports", "screenshots"
	    );
	    Files.createDirectories(screenshotDir);

	    String safeName = testCaseName.replaceAll("[^a-zA-Z0-9._-]", "_");
	    Path screenshotPath = screenshotDir.resolve(
	        safeName + "-" + UUID.randomUUID() + ".png"
	    );

	    byte[] screenshot = driver.getScreenshotAs(OutputType.BYTES);
	    Files.write(screenshotPath, screenshot);

	    return screenshotPath.toString();
	}










}

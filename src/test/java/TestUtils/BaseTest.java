//package TestUtils;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.net.URISyntaxException;
//import java.time.Duration;
//import java.util.Properties;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import Android.PageObjectModel.FormPage;
//import Android.Utils.AppiumUtils;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;
//import io.appium.java_client.service.local.AppiumDriverLocalService;
//
//public class BaseTest extends AppiumUtils {
//	private AndroidDriver driver;
//	public AppiumDriverLocalService server;
//	public FormPage formPage;
//	@BeforeClass
//	public void ConfigureAppium() throws URISyntaxException, IOException {
//
//		//fetch data from properties file
//		Properties prop=new Properties();
//		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"//src//main//java//Resources//Data.properties");
//		prop.load(fis);
//		String ipAddress=prop.getProperty("ipAddress");
//		String port= prop.getProperty("port");
//		
//		//start appium server
//		server=startAppiumServer(ipAddress,Integer.parseInt(port));
//
//		UiAutomator2Options options=new UiAutomator2Options();
//		options.setDeviceName(prop.getProperty("AndroidDeviceName"));// set device name - for emulator
//		//options.setDeviceName("Androide Device");//If we need to automate real android device 
//		//options.setApp("//src//test//java//Allapps_Drivers_Resources//ApiDemos-debug.apk");  //API Demo app
//		options.setApp(System.getProperty("user.dir")+"//src//test//java//Allapps_Drivers_Resources//General-Store.apk");    // General Store
//
//		//provid url and device details
//		driver= new AndroidDriver(server.getUrl(), options);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		formPage=new FormPage(driver);
//	}
//
//	
//	@AfterClass
//	public void tearDown() {
//
//		driver.quit();
//		server.stop();
//	}
//
//}



package TestUtils;

import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import Android.PageObjectModel.FormPage;
import Android.Utils.AppiumUtils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class BaseTest extends AppiumUtils {

    private AndroidDriver driver;
    public AppiumDriverLocalService server;
    public FormPage formPage;

    @BeforeClass(alwaysRun=true)
    public void ConfigureAppium() throws URISyntaxException, IOException {
        Path projectDir = Path.of(System.getProperty("user.dir"));
        Path propertiesPath = projectDir.resolve(
            "src/main/java/Resources/Data.properties"
        );
        Path apkPath = projectDir.resolve(
            "src/test/java/Allapps_Drivers_Resources/General-Store.apk"
        );

        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(propertiesPath)) {
            properties.load(input);
        }

        if (!Files.isRegularFile(apkPath) || !Files.isReadable(apkPath)) {
            throw new IOException("APK is missing or unreadable: " + apkPath);
        }

        String ipAddress =System.getProperty("ipAddress") !=null? System.getProperty("ipAddress") : properties.getProperty("ipAddress");
        int port = Integer.parseInt(properties.getProperty("port"));

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(properties.getProperty("AndroidDeviceName"));
        options.setApp(apkPath.toString());

        server = startAppiumServer(ipAddress, port);
        driver = new AndroidDriver(server.getUrl(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        formPage = new FormPage(driver);
    }

    public AndroidDriver getDriver() {
        return driver;
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } finally {
            if (server != null) {
                server.stop();
            }
        }
    }
}
















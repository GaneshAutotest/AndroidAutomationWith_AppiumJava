//package TestUtils;
//
//import java.io.IOException;
//
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;
//import Android.Utils.AppiumUtils;
//import io.appium.java_client.AppiumDriver;
//
//public class Listeners extends AppiumUtils implements ITestListener{
//	ExtentTest test;
//	ExtentReports extent=ExtentReport.getReporterObject();
//	AppiumDriver driver;
//
//	@Override
//	public void onTestStart(ITestResult result) {
//		// Create the report entry for this test.
//		test=extent.createTest(result.getMethod().getMethodName());
//	}
//
//	@Override
//	public void onTestSuccess(ITestResult result) {
//		test.log(Status.PASS, "Test Passed");
//	}
//
//	@Override
//	public void onTestFailure(ITestResult result) {
//		test.fail(result.getThrowable());
//
//
//		try {
//			driver=(AppiumDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//
//		try {
//
//			test.addScreenCaptureFromPath(getScrenshotPath(result.getMethod().getMethodName(),driver), result.getMethod().getMethodName());
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
//
//	@Override
//	public void onTestSkipped(ITestResult result) {
//		// Record the test as skipped.
//	}
//
//	@Override
//	public void onFinish(ITestContext context) {
//		extent.flush();
//	}
//
//}


package TestUtils;

import java.io.IOException;

import org.openqa.selenium.WebDriverException;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import Android.Utils.AppiumUtils;
import io.appium.java_client.android.AndroidDriver;

public class Listeners extends AppiumUtils implements ITestListener {

    private static final String REPORT_ENTRY = "extentReportEntry";

    private final ExtentReports extent = ExtentReport.getReporterObject();

    @Override
    public void onTestStart(ITestResult result) {
        getReportEntry(result);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        getReportEntry(result).pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = getReportEntry(result);
        test.fail(result.getThrowable());

        if (!(result.getInstance() instanceof BaseTest baseTest)) {
            return;
        }

        AndroidDriver driver = baseTest.getDriver();
        if (driver == null || driver.getSessionId() == null) {
            test.warning("Screenshot unavailable because the Appium session is inactive.");
            return;
        }

        String methodName = result.getMethod().getMethodName();

        try {
            String screenshotPath = getScreenshotPath(methodName, driver);
            test.addScreenCaptureFromPath(screenshotPath, methodName);
        } catch (IOException | WebDriverException e) {
            test.warning("Could not attach the screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = getReportEntry(result);
        Throwable cause = result.getThrowable();

        if (cause == null) {
            test.skip("Test skipped");
        } else {
            test.skip(cause);
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }

    private ExtentTest getReportEntry(ITestResult result) {
        ExtentTest test = (ExtentTest) result.getAttribute(REPORT_ENTRY);

        if (test == null) {
            test = extent.createTest(result.getMethod().getMethodName());
            result.setAttribute(REPORT_ENTRY, test);
        }

        return test;
    }
}






















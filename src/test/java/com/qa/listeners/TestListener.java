package com.qa.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.qa.driver.DriverFactory;
import com.qa.utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    private static final ExtentReports extent = createReport();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    private static ExtentReports createReport() {
        ExtentReports er = new ExtentReports();
        er.attachReporter(new ExtentSparkReporter("reports/ExtentReport.html"));
        return er;
    }

    @Override
    public void onTestStart(ITestResult result) {
        test.set(extent.createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test passed");
    }

  //  @Override
//    public void onTestFailure(ITestResult result) {
//        test.get().fail(result.getThrowable());
//        if (DriverFactory.getDriver() != null) {
//            String path = ScreenshotUtil.takeScreenshot(DriverFactory.getDriver(), result.getMethod().getMethodName());
//            // absolute path so the report can open the image from any location
//            test.get().addScreenCaptureFromPath(new File(path).getAbsolutePath());
//        }
  //  }
    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverFactory.getDriver();

        if (driver != null) {
            String path = ScreenshotUtil.takeScreenshot(driver, result.getMethod().getMethodName());
            System.out.println("Screenshot saved at: " + path);
        }
    }
    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}

package ReusableMethods;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ExtentReprt.ReportExtent;

public class Listeners implements ITestListener {

			ExtentReports ext= ReportExtent.config();
		ExtentTest test;
		
	@Override
	public void onTestStart(ITestResult result) {
		test = ext.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    	test.log(Status.PASS,"test case is passed.");
    }

    @Override
    public void onTestFailure(ITestResult result) {
    	test.log(Status.FAIL,"Test case is failed.");
    	test.addScreenCaptureFromPath("C://Users//shraddha//eclipse-workspace//SeleniumDemo//reportso", result.getMethod().getMethodName());
    }
    
    public void onFinish(ITestContext context) {
		ext.flush();
	}
    //onFinish

    	
   
}

package pnbacademy.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pnbacademy.resources.ExtentReporterNG;
//**Parallel tests failing **
//Due to multiple times multiple tests trying to access on single variable called test
//which keeping overriden that is where results are going for toss
public class Listeners extends BaseTest implements ITestListener{
ExtentTest test;
	//we can override the methods of ITestListener interface here
		//and we can use this class in our testng.xml file				
		ExtentReports extent=ExtentReporterNG.getReportNG();	
		ThreadLocal<ExtentTest> extentTest = new ThreadLocal();//Thread safe
		@Override
		public void onTestStart(ITestResult result) {
			test = extent.createTest(result.getMethod().getMethodName());
			extentTest.set(test); // unique thread id(ErrorValidationTest)-> test object creates as Map
		}
		
		@Override
		public void onTestSuccess(ITestResult result) {
			extentTest.get().log(Status.PASS, "Test Passed");
		}
		
		@Override
		public void onTestFailure(ITestResult result) {
			//response if API failed
//			System.out.println("I failed in executing Listeners Pass code"+result.getName());
//			test.log(Status.FAIL, "Test failed");
			extentTest.get().fail(result.getThrowable());
			try {
				driver=(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} 
			//Screenshot ,Attach to report
			String FilePath = null;
			try {
				FilePath = getScreenShot(result.getMethod().getMethodName(),driver);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			extentTest.get().addScreenCaptureFromPath(FilePath,result.getMethod().getMethodName() );
		}
		
		@Override
		public void onTestSkipped(ITestResult result) {
			
		}
		
		@Override
		public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
			
		}
		
		@Override
		public void onStart(ITestContext context) {
			
		}
		
		@Override
		public void onFinish(ITestContext context) {
		extent.flush();
		}
}

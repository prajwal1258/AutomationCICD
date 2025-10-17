package pnbacademy.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	public static ExtentReports getReportNG() {
			//ExtentReport ,ExtentSparkReporter
			//ExtentSparkReporter in which we configure Extent Report
			String path= System.getProperty("user.dir")+"//reports//index.html";
			ExtentSparkReporter reporter =new ExtentSparkReporter(path);
			reporter.config().setReportName("Web Automation results");
			reporter.config().setDocumentTitle("Test Results");
			
			//ExtentReport where we execute and create entry
			ExtentReports extent = new ExtentReports();
			extent.attachReporter(reporter);
			extent.setSystemInfo("Automation Tester", "Prajwal Bodhale");
			return extent;
	}
}

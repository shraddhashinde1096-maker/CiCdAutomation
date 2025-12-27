package ExtentReprt;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportExtent {
	
	public static ExtentReports config () {
	
	String path = "C://Users//shraddha//eclipse-workspace//SeleniumDemo//reportso//index.html";
		ExtentSparkReporter er = new ExtentSparkReporter(path);
		er.config().setReportName("TestReportAll");
		er.config().setDocumentTitle("ShraddhaReport");

		  ExtentReports exe = new ExtentReports();
		exe.attachReporter(er);
		exe.setSystemInfo("Tester","Shraddha Shinde");
		return exe;
	}
	
}

package report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import dynamic_code.Base_Class;

public class Createreport extends Base_Class{

	public static void main(String[] args) {
		String projectpath = System.getProperty("user.dir");
		ExtentSparkReporter esr = new ExtentSparkReporter(projectpath + "\\report\\reportgenerated");

		esr.config().setDocumentTitle("automation report");
		esr.config().setReportName("ecommerce report");
		esr.config().setTheme(Theme.STANDARD);

		ExtentReports er = new ExtentReports();
		er.attachReporter(esr);

		// system configuration

		er.setSystemInfo("OS", "window");
		er.setSystemInfo("browser", "chrome");
		er.setSystemInfo("Domain", "ecommerce");
		er.setSystemInfo("application", "flipkart");
		er.setSystemInfo("QA", "Harish");

		ExtentTest et = er.createTest("Launchbrowser");
		et.log(Status.INFO, "launchbrowser");
		ExtentTest et1 = er.createTest("Hit URl");
		et1.log(Status.PASS, "PAss hit url");
		ExtentTest et2 = er.createTest("click on serchfunctinallity");
		et2.log(Status.FAIL, " click on searchfunctionality");
		ExtentTest et3 = er.createTest("send data");
		et3.log(Status.SKIP, "send data");
		
		launch_browser("chrome");
		HitURL("https://www.flipkart.com/");

		er.flush();
	}

}

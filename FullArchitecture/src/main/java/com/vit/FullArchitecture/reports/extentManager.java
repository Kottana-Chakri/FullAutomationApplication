package com.vit.FullArchitecture.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentManager {
	public static ExtentReports extent;
	 
    public static ExtentReports getReport() {
 
        if (extent == null) {
 
            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                            "./reports/ExtentReport.html");
 
            reporter.config()
                    .setReportName(
                            "Automation Test Report");
 
            reporter.config()
                    .setDocumentTitle(
                            "Selenium Framework");
 
            extent = new ExtentReports();
 
            extent.attachReporter(reporter);
 
            extent.setSystemInfo(
                    "Tester",
                    "Pradeep");
        }
 
        return extent;
}
}

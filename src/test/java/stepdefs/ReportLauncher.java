package stepdefs;

import org.testng.annotations.AfterSuite;

import java.awt.*;
import java.io.File;

public class ReportLauncher {
    @AfterSuite
    public void openExtentReport() {
        try {
            File report = new File("target/ExtentReport.html");
            if (report.exists()) {
                Desktop.getDesktop().browse(report.toURI());
            } else {
                System.out.println("Extent report not found: " + report.getAbsolutePath());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

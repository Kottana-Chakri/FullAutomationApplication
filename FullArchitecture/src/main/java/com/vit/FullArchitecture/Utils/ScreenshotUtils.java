package com.vit.FullArchitecture.Utils;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver,
            String testName) {

        try {

            File folder = new File("screenshots");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            String timeStamp =
                    LocalDateTime.now()
                    .format(DateTimeFormatter
                    .ofPattern("yyyyMMdd_HHmmss"));

            File source =
                    ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            String path ="screenshots/"+ testName+ "_"+ timeStamp+ ".png";

            File destination = new File(path);

            java.nio.file.Files.copy(
                    source.toPath(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING);

            return destination.getAbsolutePath();

        }
        catch(Exception e) {

            throw new RuntimeException(
                    "Unable to take Screenshot",e);
        }
    }
}
package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String takeScreenshot(String testName) {

        try {

            File source = ((TakesScreenshot)
                    DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            String timestamp =
                    new SimpleDateFormat("yyyyMMdd_HHmmss")
                            .format(new Date());

            String path =
                    "screenshots/" + testName + "_" + timestamp + ".png";

            File destination = new File(path);

            FileUtils.copyFile(source, destination);

            return destination.getAbsolutePath();

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}
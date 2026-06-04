package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver,
            String fileName) {

        String path =
                "screenshots/" +
                        fileName +
                        ".png";

        File src =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        File dest =
                new File(path);

        try {

            FileUtils.copyFile(src, dest);

        }
        catch (IOException e) {

            e.printStackTrace();
        }

        return path;
    }
}
package utils;

import core.DriverManager;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Helper {

    public static Reader getFileReader(String filePath) {

        InputStream is = Helper.class
                .getClassLoader()
                .getResourceAsStream(filePath);

        if (is == null) {
            throw new RuntimeException("File not found: " + filePath);
        }

        return new InputStreamReader(is);
    }

    public static String captureScreenshot(String testName) {

        try {

            TakesScreenshot ts =
                    (TakesScreenshot) DriverManager.getDriver();

            File source =
                    ts.getScreenshotAs(OutputType.FILE);

            String folderPath = "screenshots";

            File folder = new File(folderPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            String filePath = Paths.get(
                    folderPath,
                    testName + ".png"
            ).toString();

            File destination = new File(filePath);

            FileHandler.copy(source, destination);

            attachScreenshotToAllure(testName);

            Log.info(
                    "Screenshot taken: "
                            + destination.getAbsolutePath()
            );

            return destination.getAbsolutePath();

        } catch (IOException e) {

            Log.error(
                    "Exception while taking screenshot: "
                            + e.getMessage()
            );
        }

        return null;
    }

    @Attachment(
            value = "{screenshotName}",
            type = "image/png"
    )
    public static byte[] attachScreenshotToAllure(
            String screenshotName
    ) {

        try {

            TakesScreenshot ts =
                    (TakesScreenshot) DriverManager.getDriver();

            File source =
                    ts.getScreenshotAs(OutputType.FILE);

            return Files.readAllBytes(source.toPath());

        } catch (Exception e) {

            Log.error(
                    "Cannot attach screenshot to Allure: "
                            + e.getMessage()
            );
        }

        return new byte[0];
    }
}
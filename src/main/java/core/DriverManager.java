package core;

import io.github.cdimascio.dotenv.Dotenv;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverManager {

    private static final ThreadLocal<WebDriver> webDriver = new ThreadLocal<>();

    public DriverManager(
            String browserType,
            boolean isRemote
    ) {

        initializeDriver(browserType, isRemote);
    }

    private void initializeDriver(
            String browserType,
            boolean isRemote
    ) {

        Dotenv dotenv = Dotenv.load();

        String headless = dotenv.get("HEADLESS");

        switch (browserType.toLowerCase()) {

            case "chrome":

                ChromeOptions chromeOptions = new ChromeOptions();

                chromeOptions.addArguments("--window-size=1920,1080");

                chromeOptions.setCapability(
                        "se:name",
                        "Automation Test Chrome"
                );

                if ("true".equalsIgnoreCase(headless)) {

                    chromeOptions.addArguments("--headless=new");
                }

                if (isRemote) {

                    try {

                        webDriver.set(
                                new RemoteWebDriver(
                                        new URL(TestSetting.getGridUrl()),
                                        chromeOptions
                                )
                        );

                    } catch (MalformedURLException e) {

                        throw new RuntimeException(e);
                    }

                } else {

                    webDriver.set(
                            new ChromeDriver(chromeOptions)
                    );
                }

                break;

            case "firefox":

                FirefoxOptions firefoxOptions = new FirefoxOptions();

                firefoxOptions.addArguments("--width=1920");

                firefoxOptions.addArguments("--height=1080");

                firefoxOptions.setCapability(
                        "se:name",
                        "Automation Test Firefox"
                );

                if ("true".equalsIgnoreCase(headless)) {

                    firefoxOptions.addArguments("--headless");
                }

                if (isRemote) {

                    try {

                        webDriver.set(
                                new RemoteWebDriver(
                                        new URL(TestSetting.getGridUrl()),
                                        firefoxOptions
                                )
                        );

                    } catch (MalformedURLException e) {

                        throw new RuntimeException(e);
                    }

                } else {

                    webDriver.set(
                            new FirefoxDriver(firefoxOptions)
                    );
                }

                break;

            case "edge":

                EdgeOptions edgeOptions = new EdgeOptions();

                edgeOptions.addArguments("--window-size=1920,1080");

                edgeOptions.setCapability(
                        "se:name",
                        "Automation Test Edge"
                );

                if ("true".equalsIgnoreCase(headless)) {

                    edgeOptions.addArguments("--headless=new");
                }

                if (isRemote) {

                    try {

                        webDriver.set(
                                new RemoteWebDriver(
                                        new URL(TestSetting.getGridUrl()),
                                        edgeOptions
                                )
                        );

                    } catch (MalformedURLException e) {

                        throw new RuntimeException(e);
                    }

                } else {

                    webDriver.set(
                            new EdgeDriver(edgeOptions)
                    );
                }

                break;

            default:

                throw new RuntimeException(
                        "Browser not supported: " + browserType
                );
        }
    }

    // Method cũ
    public static WebDriver getWebDriver() {

        return webDriver.get();
    }

    // Thêm method này để dùng chung
    public static WebDriver getDriver() {

        return webDriver.get();
    }

    public static void quitDriver() {

        if (webDriver.get() != null) {

            webDriver.get().quit();

            webDriver.remove();
        }
    }
}
// import io.github.cdimascio.dotenv.Dotenv;
// import org.openqa.selenium.WebDriver;
// import core.DriverManager;

// public class TestSelenium {
//     public static void main(String[] args) {

//         Dotenv dotenv = Dotenv.load();

//         String browser = dotenv.get("BROWSER");
//         String url = dotenv.get("URL");

//         new DriverManager(browser);

//         WebDriver driver = DriverManager.getWebDriver();

//         driver.get(url);

//         System.out.println("Title: " + driver.getTitle());

//         DriverManager.quitDriver();
//     }
// }
// package tests;

// import org.testng.annotations.Test;

// import core.BaseTest;
// import pages.SwitchWindowPage;

// public class SwitchWindowTest extends BaseTest {

//     @Test
//     public void openNewTabSuccessfully() {

//         SwitchWindowPage switchWindowPage =
//                 new SwitchWindowPage();

//         logStep("Open windows page");

//         switchWindowPage.openPage(
//                 "https://demo.automationtesting.in/Windows.html"
//         );

//         String parentWindow =
//                 switchWindowPage.getCurrentWindowHandle();

//         logStep("Click open new tab");

//         switchWindowPage.clickOpenNewWindow();

//         logStep("Switch to Selenium window");

//         switchWindowPage.switchWindowByTitle("Selenium");

//         logStep("Verify title");

//         verifyEquals(
//                 switchWindowPage.getCurrentTitle(),
//                 "Selenium",
//                 "Verify Selenium title"
//         );

//         logStep("Close child windows");

//         switchWindowPage.closeAllWindowsExceptParent(
//                 parentWindow
//         );
//     }
// }
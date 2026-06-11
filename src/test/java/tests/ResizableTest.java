// package tests;

// import org.testng.annotations.Test;

// import core.BaseTest;
// import pages.ResizablePage;

// public class ResizableTest extends BaseTest {

//     @Test(groups = {"medium"})
//     public void resizeBoxIntoCenterSuccessfully() {

//         ResizablePage resizablePage = new ResizablePage();

//         logStep("Open resizable page");
//         resizablePage.openPage(
//                 "https://demo.automationtesting.in/Resizable.html"
//         );

//         logStep("Resize box into center");
//         resizablePage.resizeBoxToCenter();

//         logStep("Add alert");
//         resizablePage.addAlert();
//     }
// }
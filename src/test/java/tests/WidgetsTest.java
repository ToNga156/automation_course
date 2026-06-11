// package tests;

// import org.testng.annotations.Test;

// import core.BaseTest;
// import pages.WidgetsPage;

// public class WidgetsTest extends BaseTest {

//     @Test
//     public void datePickerDisabledSuccessfully() {

//         WidgetsPage widgetsPage = new WidgetsPage();

//         logStep("Open widgets page");
//         widgetsPage.openPage(
//                 "https://demo.automationtesting.in/Datepicker.html"
//         );

//         logStep("Open disabled date picker");
//         widgetsPage.openDatePickerDisabled();

//         logStep("Select date");
//         widgetsPage.selectDate("15/05/2026");
//     }
// }
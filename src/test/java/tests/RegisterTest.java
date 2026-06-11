package tests;

import org.testng.annotations.Test;

import constants.FileConstans;
import core.BaseTest;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    @Test
    public void testRegisterSuccessfully() {

        RegisterPage registerPage = new RegisterPage();

        logStep("Step 1: Open register page");
        registerPage.openPage("https://demo.automationtesting.in/Register.html");

        logStep("Step 2: Input first name");
        registerPage.inputFirstName("Nga");

        logStep("Step 3: Input last name");
        registerPage.inputLastName("Nguyen");

        logStep("Step 4: Input address");
        registerPage.inputAddress("Da Nang");

        logStep("Step 5: Input email");
        registerPage.inputEmail("nga@test.com");

        logStep("Step 6: Input phone");
        registerPage.inputPhone("0123456789");

        logStep("Step 7: Upload file");
        registerPage.uploadFile(FileConstans.UPLOAD_FILE);

        logStep("Step 8: Select gender");
        registerPage.selectGender("FeMale");

        logStep("Step 9: Select hobbies");
        registerPage.selectHobby();

        logStep("Step 10: Select language");
        registerPage.selectLanguage("English");

        logStep("Step 11: Select skill");
        registerPage.selectSkill("Java");

        logStep("Step 12: Select country");
        registerPage.selectCountrySearch("India");

        logStep("Step 13: Select DOB");
        registerPage.selectDOB("2000", "May", "10");

        logStep("Step 14: Enter password");
        registerPage.enterPassword("123456");

        logStep("Step 15: Enter confirm password");
        registerPage.enterConfirmPassword("123456");

        logStep("Step 16: Click submit");
        registerPage.clickSubmit();
    }
}
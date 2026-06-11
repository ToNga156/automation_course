package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import constants.FileConstans;

class RegisterLocator extends CommonLocators {

    public static final By TXT_FIRSTNAME = By.xpath("//input[@placeholder='First Name']");
    public static final By TXT_LASTNAME = By.xpath("//input[@placeholder='Last Name']");
    public static final By TXT_ADDRESS = By.xpath("//textarea[@ng-model='Adress']");
    public static final By TXT_EMAIL = By.xpath("//input[@type='email']");
    public static final By TXT_PHONE = By.xpath("//input[@type='tel']");
    public static final By TXT_UPLOAD_FILE = By.id("imagesrc");
    public static By RDO_GENDER(String gender) {
        return By.xpath("//input[@name='radiooptions' and @value='" + gender + "']");
    }
    public static final By CHK_HOBBY_CRICKET = By.id("checkbox1");
    public static final By CHK_HOBBY_MOVIES = By.id("checkbox2");
    public static final By LBL_LANGUAGES = By.id("msdd");
    public static By OPTION_LANGUAGE(String language) {
        return By.xpath("//a[text()='" + language + "']");
    }
    public static final By DDL_SKILLS = By.id("Skills");
    public static final By DDL_COUNTRY = By.id("countries");
    public static final By DDL_SELECT_COUNTRY = By.xpath("//span[@role='combobox']");
    public static final By TXT_SEARCH_COUNTRY = By.xpath("//input[@type='search']");
    public static By OPTION_SELECT_COUNTRY(String country) {
        return By.xpath("//li[contains(text(),'" + country + "')]");
    }
    public static final By DDL_YEAR = By.id("yearbox");
    public static final By DDL_MONTH = By.xpath("//select[@placeholder='Month']");
    public static final By DDL_DAY = By.id("daybox");
    public static final By TXT_PASSWORD = By.id("firstpassword");
    public static final By TXT_CONFIRM_PASSWORD = By.id("secondpassword");
    public static final By BTN_SUBMIT = By.id("submitbtn");
}

public class RegisterPage extends BasePage {

    public RegisterPage() {
        super();
    }

    public void openPage(String url) {
        driver.get(url);
    }

    public void inputFirstName(String firstName) {
        sendKeys(RegisterLocator.TXT_FIRSTNAME, firstName, FileConstans.MEDIUM_TIMEOUT);
    }

    public void inputLastName(String lastName) {
        sendKeys(RegisterLocator.TXT_LASTNAME, lastName, FileConstans.MEDIUM_TIMEOUT);
    }

    public void inputAddress(String address) {
        sendKeys(RegisterLocator.TXT_ADDRESS, address, FileConstans.MEDIUM_TIMEOUT);
    }

    public void inputEmail(String email) {
        sendKeys(RegisterLocator.TXT_EMAIL, email, FileConstans.MEDIUM_TIMEOUT);
    }

    public void inputPhone(String phone) {
        sendKeys(RegisterLocator.TXT_PHONE, phone, FileConstans.MEDIUM_TIMEOUT);
    }

    public void uploadFile(String filePath) {
        sendKeys(RegisterLocator.TXT_UPLOAD_FILE, filePath, FileConstans.MEDIUM_TIMEOUT);
    }

    public void selectGender(String gender) {
        clickElement(RegisterLocator.RDO_GENDER(gender), FileConstans.MEDIUM_TIMEOUT);
    }

    public void selectHobby() {
        clickElement(RegisterLocator.CHK_HOBBY_CRICKET, FileConstans.MEDIUM_TIMEOUT);
        clickElement(RegisterLocator.CHK_HOBBY_MOVIES, FileConstans.MEDIUM_TIMEOUT);
    }

    public void selectLanguage(String language) {
        clickElement(RegisterLocator.LBL_LANGUAGES, FileConstans.MEDIUM_TIMEOUT);
        clickElement(RegisterLocator.OPTION_LANGUAGE(language), FileConstans.MEDIUM_TIMEOUT);
    }

    public void selectSkill(String skill) {
        new Select(getElement(RegisterLocator.DDL_SKILLS, FileConstans.MEDIUM_TIMEOUT))
                .selectByVisibleText(skill);
    }

    public void selectCountry(String country) {
        new Select(getElement(RegisterLocator.DDL_COUNTRY, FileConstans.MEDIUM_TIMEOUT))
                .selectByVisibleText(country);
    }

    public void selectCountrySearch(String country) {
        clickElement(RegisterLocator.DDL_SELECT_COUNTRY, FileConstans.MEDIUM_TIMEOUT);
        sendKeys(RegisterLocator.TXT_SEARCH_COUNTRY, country, FileConstans.MEDIUM_TIMEOUT);
        clickElement(RegisterLocator.OPTION_SELECT_COUNTRY(country), FileConstans.MEDIUM_TIMEOUT);
    }

    public void selectDOB(String year, String month, String day) {
        new Select(getElement(RegisterLocator.DDL_YEAR, FileConstans.MEDIUM_TIMEOUT))
                .selectByVisibleText(year);

        new Select(getElement(RegisterLocator.DDL_MONTH, FileConstans.MEDIUM_TIMEOUT))
                .selectByVisibleText(month);

        new Select(getElement(RegisterLocator.DDL_DAY, FileConstans.MEDIUM_TIMEOUT))
                .selectByVisibleText(day);
    }

    public void enterPassword(String password) {
        sendKeys(RegisterLocator.TXT_PASSWORD, password, FileConstans.MEDIUM_TIMEOUT);
    }

    public void enterConfirmPassword(String password) {
        sendKeys(RegisterLocator.TXT_CONFIRM_PASSWORD, password, FileConstans.MEDIUM_TIMEOUT);
    }

    public void clickSubmit() {
        clickElement(RegisterLocator.BTN_SUBMIT, FileConstans.MEDIUM_TIMEOUT);
    }
}
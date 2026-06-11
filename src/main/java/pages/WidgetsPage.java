package pages;

import constants.FileConstans;
import org.openqa.selenium.By;

class WidgetsLocator extends CommonLocators {
    public static final By TXT_DATEPICKER_DISABLED = By.id("datepicker1");
    public static final By LBL_MONTH_YEAR = By.xpath("//div[@class='ui-datepicker-title']");
    public static final By BTN_NEXT = By.xpath("//a[@data-handler='next']");
    public static final By BTN_PREVIOUS = By.xpath("//a[@data-handler='prev']");
    public static By DAY(String day) {
        return By.xpath("//a[text()='" + day + "']");
    }
}

public class WidgetsPage extends BasePage {
    public WidgetsPage() {
        super();
    }

    public void openPage(String url) {
        driver.get(url);
    }

    public void openDatePickerDisabled() {
        clickElement(WidgetsLocator.TXT_DATEPICKER_DISABLED, FileConstans.MEDIUM_TIMEOUT);
    }

    public void selectDate(String date) {

        String[] dateParts = date.split("/");

        String monthString = dateParts[0];
        String day = String.valueOf(Integer.parseInt(dateParts[1]));
        String year = dateParts[2];

        int monthNumber = Integer.parseInt(monthString);

        String month = convertNumberToMonth(monthNumber);

        while (true) {

            String currentMonthYear = getElement(
                    WidgetsLocator.LBL_MONTH_YEAR,
                    FileConstans.MEDIUM_TIMEOUT
            ).getText();

            String expectedMonthYear = month + " " + year;

            if (currentMonthYear.equals(expectedMonthYear)) {
                break;
            }

            String[] current = currentMonthYear.split(" ");

            String currentMonth = current[0];

            int currentYear = Integer.parseInt(current[1]);

            if (isTargetAfter(
                    currentMonth,
                    currentYear,
                    month,
                    Integer.parseInt(year)
            )) {

                clickElement(
                        WidgetsLocator.BTN_NEXT,
                        FileConstans.MEDIUM_TIMEOUT
                );

            } else {

                clickElement(
                        WidgetsLocator.BTN_PREVIOUS,
                        FileConstans.MEDIUM_TIMEOUT
                );
            }
        }

        clickElement(
                WidgetsLocator.DAY(day),
                FileConstans.MEDIUM_TIMEOUT
        );
    }

    public String getSelectedDate() {
        return getElement(
                WidgetsLocator.TXT_DATEPICKER_DISABLED,
                FileConstans.MEDIUM_TIMEOUT
        ).getAttribute("value");
    }

    private boolean isTargetAfter(String currentMonth, int currentYear, String targetMonth, int targetYear) {
        int currentMonthValue = convertMonthToNumber(currentMonth);
        int targetMonthValue = convertMonthToNumber(targetMonth);

        if (targetYear > currentYear) {
            return true;
        }

        if (targetYear < currentYear) {
            return false;
        }

        return targetMonthValue > currentMonthValue;
    }

    private String convertNumberToMonth(int monthNumber) {
        switch (monthNumber) {
            case 1:
                return "January";
            case 2:
                return "February";
            case 3:
                return "March";
            case 4:
                return "April";
            case 5:
                return "May";
            case 6:
                return "June";
            case 7:
                return "July";
            case 8:
                return "August";
            case 9:
                return "September";
            case 10:
                return "October";
            case 11:
                return "November";
            case 12:
                return "December";
            default:
                throw new RuntimeException("Invalid month number: " + monthNumber);
        }
    }

    private int convertMonthToNumber(String month) {
        switch (month.toLowerCase()) {
            case "january":
                return 1;
            case "february":
                return 2;
            case "march":
                return 3;
            case "april":
                return 4;
            case "may":
                return 5;
            case "june":
                return 6;
            case "july":
                return 7;
            case "august":
                return 8;
            case "september":
                return 9;
            case "october":
                return 10;
            case "november":
                return 11;
            case "december":
                return 12;
            default:
                throw new RuntimeException("Invalid month: " + month);
        }
    }
}
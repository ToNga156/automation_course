package pages;

import constants.FileConstans;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

class DatatableLocator extends CommonLocators {
    public static final By LIST_COLUMN = By.xpath("//table[@id='example']//thead//th");
    public static final By LIST_ROW = By.xpath("//table[@id='example']//tbody/tr");
}

public class DatatablePage extends BasePage {

    public DatatablePage() {
        super();
    }

    public void openPage(String url) {
        driver.get(url);
    }

    public int getColumnIndex(String columnName) {
        List<WebElement> columns = driver.findElements(DatatableLocator.LIST_COLUMN);

        for (int i = 0; i < columns.size(); i++) {
            String currentColumn = columns.get(i).getText().trim();

            if (currentColumn.equals(columnName)) {
                return i + 1;
            }
        }

        return -1;
    }

    // public String getColumnNameByIndex(int index) {
    //     return getElement(By.xpath("//table[@id='example']//thead//th[" + index + "]"), FileConstans.MEDIUM_TIMEOUT).getText().trim();
    // }

    public int getRowIndex(String columnName, String cellValue) {
        int columnIndex = getColumnIndex(columnName);

        if (columnIndex == -1) {
            return -1;
        }

        List<WebElement> rows = driver.findElements(
                DatatableLocator.LIST_ROW
        );

        for (int i = 0; i < rows.size(); i++) {
            String currentCellValue = driver.findElement(By.xpath("//table[@id='example']//tbody/tr[" + (i + 1) + "]/td[" + columnIndex + "]")).getText().trim();

            if (currentCellValue.equals(cellValue)) {
                return i + 1;
            }
        }

        return -1;
    }
}
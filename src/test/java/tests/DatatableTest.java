package tests;

import org.testng.annotations.Test;

import core.BaseTest;
import pages.DatatablePage;

public class DatatableTest extends BaseTest {

    @Test(groups = {"medium"})
    public void verifyColumnPositionSuccessfully() {

        DatatablePage datatablePage = new DatatablePage();

        logStep("Open datatable page");
        datatablePage.openPage("https://datatables.net/");

        logStep("Get existing row index");
        int existingRowIndex = datatablePage.getRowIndex("Position", "Junior Technical Author");

        logStep("Verify existing row index");
        verifyEquals(existingRowIndex, 3, "Verify Junior Technical Author row index");

        logStep("Get non-existing row index");
        int nonExistingRowIndex = datatablePage.getRowIndex("Position", "Panda");

        logStep("Verify non-existing row index");
        verifyEquals(nonExistingRowIndex, -1, "Verify non-existing row index");
    }
}
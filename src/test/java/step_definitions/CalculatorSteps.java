package step_definitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;

import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class CalculatorSteps {

    @Then("I make sure my calculator function is working correctly:")
    public void calculatorFunction(DataTable dataTable) {

        List<Map<String, String>> rows =
                dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : rows) {
            int a = Integer.parseInt(row.get("a"));
            int b = Integer.parseInt(row.get("b"));
            int expectedResult =
                    Integer.parseInt(row.get("result"));
            int actualResult = a + b;
            System.out.println(
                    a + " + " + b + " = " + actualResult
            );
            Assert.assertEquals(
                    actualResult,
                    expectedResult,
                    "Calculation is incorrect"
            );
        }
        System.out.println("All calculations passed");
    }
}
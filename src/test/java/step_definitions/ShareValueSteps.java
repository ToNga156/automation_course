package step_definitions;
import core.ShareValueManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class ShareValueSteps {
    @Given("I set {string} value to {string} in this scenario")
    public void setSharedValue(String key, String value) {
        ShareValueManager.setValue(key, value);
        System.out.println("Saved:");
        System.out.println(key + " = " + value);
    }

    @Then("I verify the retrieved {string} value is {string}")
    public void verifySharedValue(String key, String expectedValue) {
        String actualValue = ShareValueManager.getValue(key);
        System.out.println("Retrieved:");
        System.out.println(key + " = " + actualValue);
        Assert.assertEquals(actualValue, expectedValue, "Shared value does not match");
    }
}
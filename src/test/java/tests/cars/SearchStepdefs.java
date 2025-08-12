package tests.cars;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import tests.BaseTest;

import java.io.IOException;

public class SearchStepdefs extends BaseTest {

    public SearchStepdefs() throws IOException {
    }

    @Given("User can search for {string}")
    public static void userCanSearchFor(String carType) {
        browser.search.searchByCarType(carType);
    }
    @When("User click on search button")
    public void userClickOnSearchButton() {
        browser.search.clickOnSearchButton();

    }
    @When("User click on Manual checkbox")
    public void userClickOnManualCheckbox() throws InterruptedException {
        browser.search.clickOnManualCheckbox();
        Thread.sleep(5000);
    }
    @Then("the number of result should appeared {string}")
    public void theNumberOfResultShouldAppeared(String result) {
        Assert.assertEquals(browser.search.getNumberOfResult().getText(), result);
        System.out.println("Number of results: " + result.split(" ")[0]);

    }
}


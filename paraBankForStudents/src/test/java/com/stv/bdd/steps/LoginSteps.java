package com.stv.bdd.steps;

import com.stv.bdd.context.ScenarioContext;
import com.stv.factory.factorypages.AccountsOverviewPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private final ScenarioContext context;
    private AccountsOverviewPage accountsOverviewPage;

    public LoginSteps(ScenarioContext context) {
        this.context = context;
    }

    @When("the customer logs in as {string} with password {string}")
    public void theCustomerLogsInWithCredentials(String username, String password) {
        accountsOverviewPage = context.getHomePage().loginAs(username, password);
    }

    @Then("the Accounts Overview page is displayed")
    public void theAccountsOverviewPageIsDisplayed() {
        Assert.assertTrue(accountsOverviewPage.isOpened(),
                "Accounts Overview page was not displayed after login");
    }

    @Then("the left panel greets the customer with a welcome message")
    public void theLeftPanelGreetsTheCustomer() {
        Assert.assertTrue(
                accountsOverviewPage.getWelcomeText().toLowerCase().contains("welcome"),
                "Welcome greeting is missing from the left panel");
    }
}

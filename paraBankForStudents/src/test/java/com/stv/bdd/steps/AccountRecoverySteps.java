package com.stv.bdd.steps;

import com.stv.bdd.context.ScenarioContext;
import com.stv.factory.factorypages.ForgotLoginInfoPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class AccountRecoverySteps {

    private final ScenarioContext context;
    private ForgotLoginInfoPage forgotLoginInfoPage;

    public AccountRecoverySteps(ScenarioContext context) {
        this.context = context;
    }

    @When("the customer opens the account recovery form")
    public void theCustomerOpensTheAccountRecoveryForm() {
        forgotLoginInfoPage = context.getHomePage().openForgotLoginInfoPage();
    }

    @Then("the account recovery form is displayed")
    public void theAccountRecoveryFormIsDisplayed() {
        Assert.assertTrue(forgotLoginInfoPage.isOpened(),
                "Customer Lookup (account recovery) form was not displayed");
    }
}

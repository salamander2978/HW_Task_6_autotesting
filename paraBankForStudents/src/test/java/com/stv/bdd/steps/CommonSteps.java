package com.stv.bdd.steps;

import com.stv.bdd.context.ScenarioContext;
import com.stv.factory.factorypages.HomePage;
import io.cucumber.java.en.Given;
import org.testng.Assert;

public class CommonSteps {

    private final ScenarioContext context;

    public CommonSteps(ScenarioContext context) {
        this.context = context;
    }

    @Given("the ParaBank home page is open")
    public void theParaBankHomePageIsOpen() {
        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.isLoaded(), "ParaBank home page did not load");
        context.setHomePage(homePage);
    }
}

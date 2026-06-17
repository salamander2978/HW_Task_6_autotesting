package com.stv.bdd.context;

import com.stv.factory.factorypages.HomePage;

public class ScenarioContext {

    private HomePage homePage;

    public HomePage getHomePage() {
        return homePage;
    }

    public void setHomePage(HomePage homePage) {
        this.homePage = homePage;
    }
}

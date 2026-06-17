package com.stv.bdd.hooks;

import com.stv.framework.core.drivers.MyDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

import static com.stv.framework.core.lib.ParaBankPageURLs.START_URL;

public class DriverHooks {

    @Before
    public void openParaBank() {
        WebDriver driver = MyDriver.getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get(START_URL);
    }

    @After
    public void quitBrowser() {
        MyDriver.quitDriver();
    }
}

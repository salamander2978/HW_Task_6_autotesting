package com.stv.bdd.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "classpath:features",
        glue = {"com.stv.bdd.steps", "com.stv.bdd.hooks"},
        plugin = {"pretty", "summary"},
        monochrome = true
)
public class RunCucumberTest extends AbstractTestNGCucumberTests {
}

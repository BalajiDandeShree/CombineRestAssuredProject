package com.stripe.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/features/UpdateOrderUsingFormParam.feature",
        glue ={ "com.stripe","com.hooks"},
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        }
)
public class StripeRunner extends AbstractTestNGCucumberTests {
}
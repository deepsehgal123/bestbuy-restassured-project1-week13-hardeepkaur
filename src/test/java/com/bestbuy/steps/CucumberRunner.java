package com.bestbuy.steps;

import com.bestbuy.testbase.TestBase;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;



    @RunWith(CucumberWithSerenity.class)
    @CucumberOptions(
            features = "src/test/resources/feature",
            tags = "@sanity"
    )
    public class CucumberRunner extends TestBase {

    }


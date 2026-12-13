
package com.prajwal.snapdeal.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

    features = "src/test/resources/features",

    glue = {
        "com.prajwal.snapdeal.stepdefinitions",
        "com.prajwal.snapdeal.hooks"
    },

    plugin = {
        "pretty",
        "html:reports/CucumberReport.html",
        "json:reports/CucumberReport.json",
        "junit:reports/CucumberReport.xml"
    },

    monochrome = true,

    dryRun = false

)

public class CucumberTestRunner extends AbstractTestNGCucumberTests {

}

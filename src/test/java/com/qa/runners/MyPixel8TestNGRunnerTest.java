package com.qa.runners;


import io.cucumber.testng.CucumberOptions;

//1) HOW TO RUN, OPEN COMMAND LINE IN PROJECT ROOT FOLDER,TYPE "mvn test"
    // for paralell execution with testngParalelWithAndroid.xml , we can use the same command


     /**
     * An example of using TestNG when the test class does not inherit from
     * AbstractTestNGCucumberTests but still executes each scenario as a separate
     * TestNG test.
     */

    //@CucumberOptions(plugin = "message:target/cucumber-report-feature-composite.ndjson")===>this was with testNg, instead of this we copy and paste "JUnit" runner plugin from "MyRunnerTest" class
    @CucumberOptions(
            plugin = {"pretty"
                    , "html:target/Pixel8/cucumber/report.html"
                    , "summary"
                    //, "tags"
                    //, "me.jvt.cucumber.report.PrettyReports:target/Pixel8/cucumber-html-reports"
            }
            ,features = {"src/test/resources"}
            ,glue = {"com.qa.stepdef"}
            //,snippets = CAMELCASE ==>cant use with TestNG runner
            ,dryRun=false
            ,monochrome=true
            ,tags = "@alllogintests"
    )


    public class MyPixel8TestNGRunnerTest extends RunnerBase {


    }




package com.qa.runners;

import io.cucumber.java.Scenario;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.apache.logging.log4j.ThreadContext;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.openqa.selenium.OutputType;
import utils.DriverManager;
import utils.GlobalParams;
import utils.ServerManager;

import static io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"pretty"
                , "html:target/cucumber/report.html"
                , "summary"
//                , "tags"
//                , "me.jvt.cucumber.report.PrettyReports:target/Pixel3/cucumber-html-reports"
        }
        ,features = {"src/test/resources"}
        ,glue = {"com.qa.stepdef"}
        ,snippets = CAMELCASE
        ,dryRun=false
        ,monochrome=true
        ,tags = "@alllogintests"

)

public class MyRunnerTest {

        @BeforeClass //from junit,we put initializa method from Hook to here,dont want to initialize for every test, just one time is ok
        public static void initialize() throws Exception {//now methods are static

                //for start appium server, initialize appium driver,kind of setup
                GlobalParams params = new GlobalParams();

                params.initializeGlobalParams();

                ThreadContext.put("ROUTINGKEY", params.getPlatformName() + "_"
                        + params.getDeviceName());

                new ServerManager().startServer();
                new DriverManager().initializeDriver();

        }


        @AfterClass  //from junit,we put quit method from Hook to here,dont want to initialize for every test, just one time is ok
        public static void quit(){//now methods are static
//                if(scenario.isFailed()){
//                        byte[] screenshot = new DriverManager().getDriver().getScreenshotAs(OutputType.BYTES);
//                        scenario.attach(screenshot, "image/png", scenario.getName());
//                }

                //new VideoManager().stopRecording(scenario.getName());

                DriverManager driverManager = new DriverManager();
                if (driverManager.getDriver() != null) {
                        driverManager.getDriver().quit();
                        driverManager.setDriver(null);
                }

                //ServerManager serverManager = new ServerManager();
                //if (serverManager.getServer() != null) {
                //        serverManager.getServer().stop();
                //}

        }



}

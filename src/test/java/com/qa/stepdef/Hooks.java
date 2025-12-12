package com.qa.stepdef;


import com.qa.pages.VideoManager;
import io.cucumber.java.After;   //from cucumber!!!
import io.cucumber.java.Before;  //from cucumber!!!
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.ThreadContext;
import org.openqa.selenium.OutputType;
import utils.DriverManager;
import utils.GlobalParams;
import utils.ServerManager;

import java.io.IOException;

public class Hooks {



    @Before
    public void initialize() throws Exception {
        //for start appium server, initialize appium driver,kind of setup

//moved to MyRunnerTest
//        GlobalParams params = new GlobalParams();
//        params.initializeGlobalParams();
//
//        ThreadContext.put("ROUTINGKEY", params.getPlatformName() + "_"
//                + params.getDeviceName());
//
//        new ServerManager().startServer();
//        new DriverManager().initializeDriver();



        //it can stay here
        //new VideoManager().startRecording();  //===> videoManager..startRecording(); , same thing

    }

//    @After
//    public void quit(Scenario scenario) throws IOException {
//moved to MyRunnerTest
//        if(scenario.isFailed()){
//            byte[] screenshot = new DriverManager().getDriver().getScreenshotAs(OutputType.BYTES);
//            scenario.attach(screenshot, "image/png", scenario.getName());
//        }


//it can stay here
//        //new VideoManager().stopRecording(scenario.getName());
//
//        DriverManager driverManager = new DriverManager();
//
//        if(driverManager.getDriver() != null){
//            driverManager.getDriver().quit();
//            driverManager.setDriver(null);
//        }


//        ServerManager serverManager = new ServerManager();
//        if(serverManager.getServer() != null){
//            serverManager.getServer().stop();
//        }




//    }
}

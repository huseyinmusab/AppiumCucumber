package com.qa.runners;

import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.TestNGCucumberRunner;
import org.apache.logging.log4j.ThreadContext;
import org.testng.annotations.*;
import utils.DriverManager;
import utils.GlobalParams;

public class RunnerBase {

    //MyTestNGRunnerTest this name is important, otherwise mvn can not find this particular file
    //private static TestNGCucumberRunner testNGCucumberRunner;
    private static final ThreadLocal<TestNGCucumberRunner> testNGCucumberRunner = new ThreadLocal<>();

    public static TestNGCucumberRunner getRunner(){
        return testNGCucumberRunner.get();
    }

    private static void setRunner(TestNGCucumberRunner testNGCucumberRunner1){
        testNGCucumberRunner.set(testNGCucumberRunner1);
    }

    //collect the parameters from xml file before the before class
    @Parameters({"platformName", "udid", "deviceName", "systemPort","chromeDriverPort", "wdaLocalPort","webkitDebugProxyPort"})
    @BeforeClass(alwaysRun = true)
    //public void setUpClass(ITestContext context) {//from document
    public void setUpClass(String platformName, String udid, String deviceName,
                           @Optional("androidOnly") String systemPort,
                           @Optional("androidOnly") String chromeDriverPort,
                           @Optional("iOSOnly") String wdaLocalPort,
                           //@Optional("iOSOnly") String platformVersion,
                           @Optional("iOSOnly") String webkitDebugProxyPort) throws Exception {


        //ThreadContext.put("ROUTINGKEY", params.getPlatformName() + "_" + params.getDeviceName()); //MyRunnerTest, we dont use it here
        ThreadContext.put("ROUTINGKEY", platformName + "_" + deviceName); //TestNG



        GlobalParams params = new GlobalParams(); //initializeGlobalParams() normally we use this for Junit,
        // Because this is a TestNG Runner class, we cant us any more and we want to set them here
        //by doing this we initialize all our global parameters
        params.setPlatformName(platformName);
        params.setUDID(udid);
        params.setDeviceName(deviceName);

        switch(platformName){
            case "Android":
                params.setSystemPort(systemPort);
                params.setChromeDriverPort(chromeDriverPort);
                break;
            case "ios":
                params.setWdaLocalPort(wdaLocalPort);
                params.setWebkitDebugProxyPort(webkitDebugProxyPort);
                break;
        }

        //new ServerManager().startServer();
        new DriverManager().initializeDriver();

        //from document I way
        //XmlTest currentXmlTest = context.getCurrentXmlTest();
        //CucumberPropertiesProvider properties = currentXmlTest::getParameter;
        //testNGCucumberRunner = new TestNGCucumberRunner(this.getClass(), properties);
        setRunner(new TestNGCucumberRunner(this.getClass()));
    }


    @Test(groups = "cucumber", description = "Runs Cucumber Scenarios", dataProvider = "scenarios")
    public void scenario(PickleWrapper pickle, FeatureWrapper cucumberFeature) {
        //testNGCucumberRunner.runScenario(pickle.getPickle());
        getRunner().runScenario(pickle.getPickle());
    }



    @DataProvider
    public Object[][] scenarios() {
        //return testNGCucumberRunner.provideScenarios();
        return getRunner().provideScenarios();
    }




    @AfterClass(alwaysRun = true)
    public void tearDownClass() {

        DriverManager driverManager = new DriverManager();
        if (driverManager.getDriver() != null) {
            driverManager.getDriver().quit();
            driverManager.setDriver(null);
        }

        //ServerManager serverManager = new ServerManager();
        //if (serverManager.getServer() != null) {
        //        serverManager.getServer().stop();
        //}

        if(testNGCucumberRunner != null){
            //testNGCucumberRunner.finish();
            getRunner().finish();
        }
    }


}

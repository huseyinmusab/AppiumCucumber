package utils;

//import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.remote.options.BaseOptions;

import java.io.File;
import java.io.IOException;
import java.util.Properties;

public class CapabilitiesManager {
    TestUtils utils = new TestUtils();

    //public DesiredCapabilities getCaps() throws IOException {
    public BaseOptions getCaps() throws IOException {

        GlobalParams params = new GlobalParams();
        Properties props = new PropertyManager().getProps();

        try{
            utils.log().info("getting capabilities");
            //DesiredCapabilities caps = new DesiredCapabilities();
            BaseOptions options =new BaseOptions<>();
            options.setCapability("platformName", params.getPlatformName());
            options.setCapability("udid", params.getUDID());
            options.setCapability("deviceName", params.getDeviceName());

            switch(params.getPlatformName()){
                case "Android":
                    options.setCapability("automationName", props.getProperty("androidAutomationName"));
                    options.setCapability("appPackage", props.getProperty("androidAppPackage"));
                    options.setCapability("appActivity", props.getProperty("androidAppActivity"));
                    options.setCapability("systemPort", params.getSystemPort());
                    options.setCapability("chromeDriverPort", params.getChromeDriverPort());
                    String andAppUrl =getClass().getResource(props.getProperty("androidAppLocation")).getFile();
                    //String andAppUrl = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test"
                    //        + File.separator + "resources" + File.separator + "apps" + File.separator + "Android.SauceLabs.Mobile.Sample.app.2.7.1.apk";
                    utils.log().info("andAppUrl: " +andAppUrl);
                    options.setCapability("app", andAppUrl);
                    break;
                case "ios":
                    options.setCapability("automationName", props.getProperty("iOSAutomationName"));


                    //options.setUdid("60571A71-2305-44D5-9D70-CBAE7F3FF816");
                    //options.setCapability("udid","60571A71-2305-44D5-9D70-CBAE7F3FF816");

                    //String iOSAppUrl = getClass().getResource(props.getProperty("iOSAppLocation")).getFile();//this might an issue for paralel test

                    //String iOSAppUrl = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test"
                    //        + File.separator + "resources" + File.separator + "apps" + File.separator + "iOS.Simulator.SauceLabs.Mobile.Sample.app.2.7.1.app";
                    String iOSAppUrl = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test"
                            + File.separator + "resources" + File.separator + props.getProperty("iOSAppLocation");

                    utils.log().info("appUrl is" + iOSAppUrl);
                    options.setCapability("app", iOSAppUrl);

                    options.setCapability("bundleId", props.getProperty("iOSBundleId"));

                    options.setCapability("wdaLocalPort", params.getWdaLocalPort());
                    options.setCapability("webkitDebugProxyPort", params.getWebkitDebugProxyPort());

                    break;
            }
            return options;
        } catch(Exception e){
            e.printStackTrace();
            utils.log().fatal("Failed to load capabilities. ABORT!!" + e.toString());
            throw e;
        }
    }
}

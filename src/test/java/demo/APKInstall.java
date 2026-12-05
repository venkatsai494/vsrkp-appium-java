package demo;


import org.openqa.selenium.Platform;
import org.openqa.selenium.remote.DesiredCapabilities;

public class APKInstall {


    public static void main(String[] args) {
        System.out.println("Hello world");
        //First we need to setup the Desired Capabilities
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("automationName", "uiautomator2");
        dc.setCapability("deviceName", "Medium Phone API 36.1");
        dc.setCapability("app", "G:\\My Projects\\vsrkp-appium-java\\apk files\\Android_Appium_Demo.apk");
    }

}

package demo;


import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import io.appium.java_client.android.AndroidDriver;

public class APKInstall {


    public static void main(String[] args) throws MalformedURLException {
        System.out.println("Hello world");
        //First we need to set up the Desired Capabilities
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("automationName", "uiautomator2");
        dc.setCapability("deviceName", "Medium Phone API 36.1");
        dc.setCapability("app", "G:\\My Projects\\vsrkp-appium-java\\apk files\\Android_Appium_Demo.apk");

        //Create a URL and in the create method we need to pass the path which is generated while running appium server
        URL url = URI.create("http://127.0.0.1:4723").toURL();

        AndroidDriver ad = new AndroidDriver(url, dc);
        ad.quit();
    }

}

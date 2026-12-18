package demo;


import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import io.appium.java_client.android.AndroidDriver;

public class APKInstall {


    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        System.out.println("Hello world");
        //First we need to set up the Desired Capabilities
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        //for the below capabilities we need to make sure that we are exclusively mentioning appium: in the capability name otherwise we might get IllegalArgumentException
        dc.setCapability("appium:automationName", "uiautomator2");
        dc.setCapability("appium:deviceName", "Medium Phone API 36.1");
//        dc.setCapability("appium:deviceName", "samsung SM-M336BU");//When you want to install the app in real device uncomment this line and comment the above line
        dc.setCapability("appium:app", "G:\\My Projects\\vsrkp-appium-java\\apk files\\Android_Appium_Demo.apk");
        //Create a URL and in the create method we need to pass the path which is generated while running appium server
        URL url = URI.create("http://127.0.0.1:4723").toURL();
        AndroidDriver ad = new AndroidDriver(url, dc);
        Thread.sleep(5000);
        System.out.println("Application is launched");
        ad.quit();
    }

}

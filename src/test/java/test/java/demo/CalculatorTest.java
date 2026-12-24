package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import io.appium.java_client.android.AndroidDriver;

public class CalculatorTest {
    @Test
    public static void calculatorValidation(String[] args) throws InterruptedException, MalformedURLException {
        System.out.println("Hello world");
        DesiredCapabilities dc = new DesiredCapabilities();
        dc.setCapability("platformName", "Android");
        dc.setCapability("appium:automationName", "uiautomator2");
        dc.setCapability("appium:deviceName", "Medium Phone API 36.1");
        dc.setCapability("appium:app", "G:\\My Projects\\vsrkp-appium-java\\apk files\\com.google.android.calculator-7.6.apk");
        dc.setCapability("appium:appPackage","com.google.android.calculator");
        dc.setCapability("appium:appActivity","com.android.calculator2.Calculator");
        //Create a URL and in the create method we need to pass the path which is generated while running appium server
        URL url = URI.create("http://127.0.0.1:4723").toURL();
        AndroidDriver ad = new AndroidDriver(url, dc);
        Thread.sleep(5000);
        System.out.println("Application is launched");
        Thread.sleep(3000);
        ad.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.google.android.calculator:id/digit_8\"]")).click();
        ad.findElement(By.xpath("//android.widget.Button[@content-desc=\"plus\"]")).click();
        ad.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.google.android.calculator:id/digit_3\"]")).click();
        ad.findElement(By.xpath("//android.widget.Button[@content-desc=\"equals\"]")).click();
        String ans = ad.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.calculator:id/result\"]")).getText();
        Assert.assertEquals(ans, "11", "The answer is incorrect");
        ad.quit();
    }
}

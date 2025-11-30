package org.netology.appiumTests;

import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.*;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)

public class UIAutomatorTest {

    private AndroidDriver driver;

    private URL getUrl() {
        try {
            return new URL("http://127.0.0.1:4723");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @BeforeEach
    public void setUp() {
        DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
        desiredCapabilities.setCapability("platformName", "android");
        desiredCapabilities.setCapability("appium:device name", "phone");
        desiredCapabilities.setCapability("appium:appPackage", "ru.netology.testing.uiautomator");
        desiredCapabilities.setCapability("appium:appActivity", "ru.netology.testing.uiautomator.MainActivity");
        desiredCapabilities.setCapability("appium:automationName", "uiautomator2");
        desiredCapabilities.setCapability("appium:ensureWebviewsHavePages", true);
        desiredCapabilities.setCapability("appium:nativeWebScreenshot", true);
        desiredCapabilities.setCapability("appium:newCommandTimeout", 3600);
        desiredCapabilities.setCapability("appium:connectHardwareKeyboard", true);

        driver = new AndroidDriver(this.getUrl(), desiredCapabilities);
    }

    @Test
    public void emptyTextTest() {
        Locators Locator = new Locators(driver);
        String beforeText = Locator.textChanged.getText();
        Locator.input.sendKeys("   ");
        Locator.buttonChange.click();
        String afterText = Locator.textChanged.getText();
        assertEquals(beforeText, afterText);
    }

    @Test
    public void newActivityTest() {
        Locators Locator = new Locators(driver);
        Locator.input.sendKeys("Hello, user!");
        Locator.buttonActivity.click();
        String afterText = Locator.activityText.getText();
        assertEquals("Hello, user!", afterText);
        driver.navigate().back();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
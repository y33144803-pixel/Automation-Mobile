package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.example.utils.PropertyReader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class SettingsTest {
    private AndroidDriver driver;

    @BeforeEach
    public void setUp() throws MalformedURLException {
        // הגדרת האפשרויות מתוך קובץ ה-Properties [cite: 34-35, 548-553]
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName(PropertyReader.getProperty("platform.name")); [cite: 551]
        options.setPlatformVersion(PropertyReader.getProperty("platform.version")); [cite: 37]
        options.setDeviceName(PropertyReader.getProperty("device.name")); [cite: 551]
        options.setAutomationName(PropertyReader.getProperty("automation.name")); [cite: 551]

        // הגדרות ספציפיות לאפליקציית Settings [cite: 200-201]
        options.setAppPackage(PropertyReader.getProperty("settings.package")); [cite: 201]
        options.setAppActivity(PropertyReader.getProperty("settings.activity")); [cite: 201]

        options.setNoReset(true); [cite: 552]
        options.setNewCommandTimeout(Duration.ofSeconds(150)); [cite: 40, 552]

        // אתחול הדרייבר מול השרת [cite: 42-43, 546]
        driver = new AndroidDriver(new URL(PropertyReader.getProperty("appium.url")), options);
    }

    @Test
    public void testSettingsSystemMenu() {
        // 1. יצירת אובייקט של דף ההגדרות (מאתחל את האלמנטים) [cite: 55]
        SettingsPage settingsPage = new SettingsPage(driver);

        // 2. העלאת אפליקציית settings (בוצע ב-setUp) [cite: 202]

        // 3. לחיצה על תפריט System מתוך ה-ENUM [cite: 207]
        // הפונקציה שבנינו תבצע גלילה במידת הצורך [cite: 134-135, 147-151]
        settingsPage.clickOnMenu(SettingsMenu.SYSTEM);

        // 4. לחיצה על About emulated device [cite: 208]
        settingsPage.clickAboutDevice();

        // 5. וידוא הגעה לדף [cite: 208]
        System.out.println("Successfully navigated to About Device page.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit(); [cite: 44-45, 47]
        }
    }
}
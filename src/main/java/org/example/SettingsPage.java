package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class SettingsPage extends BasePage {

    public SettingsPage(AndroidDriver driver) {
        super(driver);
    }

    public void clickOnMenu(SettingsMenu menu) {
        String xpath = "//*[@text='" + menu.getMenuName() + "']";
        while (driver.findElements(AppiumBy.xpath(xpath)).isEmpty()) {
            swipe("down"); [cite: 134]
        }
        driver.findElement(AppiumBy.xpath(xpath)).click(); [cite: 57]
    }

    @AndroidFindBy(xpath = "//*[contains(@text, 'About emulated device')]")
    private WebElement aboutDeviceBtn;

    public void clickAboutDevice() {
        waitForVisibility(aboutDeviceBtn); [cite: 66]
        aboutDeviceBtn.click();
    }
}
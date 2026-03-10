package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class ClockPage extends BasePage {

    public ClockPage(AndroidDriver driver) {
        super(driver);
    }

    @AndroidFindBy(accessibility = "Timer")
    private WebElement timerTab;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_digit_1")
    private WebElement digit1;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_digit_0")
    private WebElement digit0;

    @AndroidFindBy(id = "com.google.android.deskclock:id/fab")
    private WebElement startBtn;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_time")
    private WebElement timeDisplay;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_time_text")
    private WebElement runningTimerText;

    public void goToTimer() {
        timerTab.click(); [cite: 57]
    }

    public void enterOneHour() {
        digit1.click();
        digit0.click();
        digit0.click();
    }

    public String getEnteredTime() {
        return timeDisplay.getText(); [cite: 57]
    }

    public void startTimer() {
        startBtn.click();
    }

    public String getRunningTimerValue() {
        return runningTimerText.getText(); [cite: 57]
    }
}
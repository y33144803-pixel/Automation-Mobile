package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;

public class BasePage {
    protected AndroidDriver driver;

    public BasePage(AndroidDriver driver) {
        this.driver = driver;
        // טעינת אלמנטים עם אנוטציות @AndroidFindBy [cite: 54, 55]
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    protected void waitForVisibility(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.visibilityOf(element)); [cite: 66]
    }

    public void tapOnElement(WebElement element) {
        try {
            Point location = element.getLocation(); [cite: 75]
            int centerX = location.getX() + element.getSize().getWidth() / 2; [cite: 76]
            int centerY = location.getY() + element.getSize().getHeight() / 2; [cite: 77]
            Point tapPoint = new Point(centerX, centerY);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger"); [cite: 79]
            Sequence tap = new Sequence(finger, 1); [cite: 80]

            tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), tapPoint.getX(), tapPoint.getY())); [cite: 83, 88]
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg())); [cite: 91]
            tap.addAction(new Pause(finger, Duration.ofMillis(200))); [cite: 92]
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg())); [cite: 96]

            driver.perform(Collections.singletonList(tap)); [cite: 97]
        } catch (Exception e) {
            System.out.println("Failed to tap on element: " + e.getMessage()); [cite: 101]
        }
    }

    public void swipe(String direction) {
        Dimension size = driver.manage().window().getSize(); [cite: 104, 141]
        int startX = size.getWidth() / 2;
        int startY, endY;

        if (direction.equalsIgnoreCase("down")) {
            startY = (int) (size.getHeight() * 0.8); [cite: 107]
            endY = (int) (size.getHeight() * 0.2); [cite: 107]
        } else {
            startY = (int) (size.getHeight() * 0.2); [cite: 109]
            endY = (int) (size.getHeight() * 0.8); [cite: 109]
        }

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger"); [cite: 111]
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY)); [cite: 116-117]
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg())); [cite: 119]
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY)); [cite: 123-124]
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg())); [cite: 128]

        driver.perform(Collections.singletonList(swipe)); [cite: 129]
    }
}
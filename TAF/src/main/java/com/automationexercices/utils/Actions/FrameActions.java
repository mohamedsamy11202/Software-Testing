package com.automationexercices.utils.Actions;

import com.automationexercices.utils.WaitManager;
import com.automationexercices.utils.logs.LogsManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FrameActions {
    private final WebDriver driver;
    private final WaitManager waitManager;

    public FrameActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    /**
     * Switches to the frame by index
     * @param index The index of the frame to switch to
     */
    public void switchToFrameByIndex(int index) {
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().frame(index);
                LogsManager.info("Switched to frame with index: " + index);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    /**
     * Switches to the frame by name or ID
     * @param nameOrId The name or ID of the frame to switch to
     */
    public void switchToFrameByNameOrId(String nameOrId) {
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().frame(nameOrId);
                LogsManager.info("Switched to frame with name or ID: " + nameOrId);
                return true;
            } catch (Exception e) {
                return false;
            }
        });

    }

    /**
     * Switches to the frame by WebElement
     * @param frameElement The WebElement of the frame to switch to
     */
    public void switchToFrameByElement(By frameElement) {
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().frame(d.findElement(frameElement));
                LogsManager.info("Switched to frame with element: " + frameElement.toString());
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    /**
     * Switches back to the default content
     */
    public void switchToDefaultContent() {
        waitManager.fluentWait().until(d ->
        {
            try {
                d.switchTo().defaultContent();
                LogsManager.info("Switched back to default content");
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }
}

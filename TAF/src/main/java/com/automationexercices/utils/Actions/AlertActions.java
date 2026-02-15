package com.automationexercices.utils.Actions;

import com.automationexercices.utils.WaitManager;
import com.automationexercices.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;

public class AlertActions {
    private final WebDriver driver;
    private final WaitManager waitManager;

    public AlertActions(WebDriver driver) {
        this.driver = driver;
        this.waitManager = new WaitManager(driver);
    }

    /**
     * Accepts the alert
     */

    public void acceptAlert() {
        waitManager.fluentWait().until(driver1 ->
            {
                try{
                    driver.switchTo().alert().accept();
                    return true;
                }
                catch (Exception e){
                    LogsManager.error("Failed to accept alert: " , e.getMessage());
                    return false;
                }
            });
    }


    /**
     * Dismisses the alert
     */

    public void dismissAlert() {
        waitManager.fluentWait().until(driver1 ->
            {
                try{
                    driver.switchTo().alert().dismiss();
                    return true;
                }
                catch (Exception e){
                    LogsManager.error("Failed to dismiss alert: " , e.getMessage());
                    return false;
                }
            });
    }

    /**
     * Gets the text from the alert
     * @return The text from the alert
     */

    //get text from alert
    public String getAlertText() {
        return waitManager.fluentWait().until(driver1 ->
        {
            try {
                String text = driver.switchTo().alert().getText();
                return !text.isEmpty() ? text : null;
            } catch (Exception e) {
                LogsManager.error("Failed to get text to alert: " , e.getMessage());
                return null;
            }
        });
    }


    /**
     * Sets the text in the alert
     * @param text The text to be set in the alert
     */
    public void sendTextToAlert(String text) {
        waitManager.fluentWait().until(driver1 ->
        {
            try {
                driver.switchTo().alert().sendKeys(text);
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to send text to alert: " , e.getMessage());
                return false;
            }
        });

    }
}

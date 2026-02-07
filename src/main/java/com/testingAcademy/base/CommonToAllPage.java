package com.testingAcademy.base;

import com.testingAcademy.utils.PropertiesReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static com.testingAcademy.driver.DriverManager.getDriver;

public class CommonToAllPage {

    //common to all page

    public void  openVWOUrl(){

        getDriver().get(PropertiesReader.readkey("url"));
    }

    public void openOrangeHRMurl(){
        getDriver().get(PropertiesReader.readkey("ohr_url"));

    }

    public void openKatalonUrl(){

        getDriver().get(PropertiesReader.readkey("katalon_url"));
    }

    public void click(By by){
        getDriver().findElement(by).click();
    }

    public void clickElement(WebElement by){
        by.click();

    }
    public void enterInput(By by, String key) {
        getDriver().findElement(by).sendKeys(key);
    }
    public void enterInput(WebElement by, String key) {

        by.sendKeys(key);
    }

    public String getText(By by){

        return getDriver().findElement(by).getText();
    }

    public String getText(WebElement by){
        return by.getText();
    }

}

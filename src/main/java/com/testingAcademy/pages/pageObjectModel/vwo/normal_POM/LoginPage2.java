package com.testingAcademy.pages.pageObjectModel.vwo.normal_POM;

import com.testingAcademy.utils.PropertiesReader;
import com.testingAcademy.utils.WaitHelpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage2 {


    //Page Class
    WebDriver driver;

    //Step 0 - Param constructor

  public LoginPage2(WebDriver driver){
      this.driver = driver;

  }



    //Step 1 - Page Locators

    private By username = By.id("login-username");
    private By password = By.id("login-password");
    private  By signButton = By.id("js-login-btn");
    private By error_message = By.id("js-notification-box-msg");







    //Step 2 - Page Actions  finding of any element and interacting of an element


    public String loginToVWOLoginInvalidCreds(String user, String pwd ){
        driver.get(PropertiesReader.readkey("url"));
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(signButton).click();

        WaitHelpers.checkVisibility(driver,error_message);
        String error_message_text = driver.findElement(error_message).getText();
        return error_message_text;


    }


    public  String loginToVWOLoginValidCreds(String user , String pwd ){

        driver.get(PropertiesReader.readkey("url"));
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(signButton).click();


        //Wait - Thread sleep

       // WaitHelpers.waitJVM(5000);


        return user;
    }


}

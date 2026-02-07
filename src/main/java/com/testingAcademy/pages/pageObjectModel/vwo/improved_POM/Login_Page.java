package com.testingAcademy.pages.pageObjectModel.vwo.improved_POM;

import com.testingAcademy.base.CommonToAllPage;
import com.testingAcademy.utils.WaitHelpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static com.testingAcademy.driver.DriverManager.getDriver;

public class Login_Page  extends CommonToAllPage {

    //WebDriver
    //Page  class
    //Page Locators
    //Page Actions

    WebDriver driver;
    public Login_Page(WebDriver driver){
        this.driver=driver;
    }



    private By username = By.id("login-username");
    private By password = By.id("login-password");
    private  By signButton = By.id("js-login-btn");
    private By error_message = By.id("js-notification-box-msg");


    public String loginToVWOLoginInvalidCreds(String user, String pwd) {
        openVWOUrl();
        enterInput(username,user);
        enterInput(password,pwd);
        clickElement((WebElement)signButton);

        WaitHelpers.checkVisibility(getDriver(),error_message);
        return getText(error_message);
    }


    public void loginToVWOLoginValidCreds(String user, String pwd){

        openVWOUrl();
        enterInput(username,user);
        enterInput(password,pwd);
        clickElement((WebElement)signButton);

        WaitHelpers.waitJVM(5000);




    }

}

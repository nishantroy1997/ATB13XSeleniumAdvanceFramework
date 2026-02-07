package com.testingAcademy.pages.pageObjectModel.vwo.normal_POM;

import com.testingAcademy.utils.WaitHelpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {


    WebDriver driver;

    //parameterised constructor

    public  DashboardPage(WebDriver driver){
        this.driver= driver;


    }


    // Page locaters

    private By userNameOnDashboard = By.xpath("//h6");

    public String loggerInUserName(){

        WaitHelpers.waitJVM(10000);
        driver.get("https://app.vwo.com/#/dashboard");
        return driver.findElement(userNameOnDashboard).getText();




    }



}

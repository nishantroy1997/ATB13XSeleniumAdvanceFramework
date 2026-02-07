package com.testingAcademy.pages.pageObjectModel.vwo.improved_POM;

import com.testingAcademy.base.CommonToAllPage;
import com.testingAcademy.utils.WaitHelpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashBoard_Page extends CommonToAllPage {

    WebDriver driver;

    public DashBoard_Page(WebDriver driver) {
        this.driver=driver;

    }

    private By userNameOnDashboard = By.xpath("//h6");

    public String loggedInUserName(){

        WaitHelpers.waitJVM(10000);
        driver.get("https://app.vwo.com/#/dashboard");
        return driver.findElement(userNameOnDashboard).getText();



    }





}

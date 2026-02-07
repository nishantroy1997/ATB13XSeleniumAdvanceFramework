package com.testingAcademy.tests.vwo.PageObjectModelTC;

import com.testingAcademy.pages.pageObjectModel.vwo.normal_POM.DashboardPage;
import com.testingAcademy.pages.pageObjectModel.vwo.normal_POM.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class TestVWOLogin {

    //D
    //L



    //V = verification of testcase by assertion

    @Owner("Nishant")
    @Description("Verify that with invalid email ,pass , error message is shown")
    @Test
    public void test_negative_vwo_login(){

        //1. first code will be Driver Manager   D

        WebDriver driver = new ChromeDriver();

        //2. second Page Class Code (POM Code)   L

        LoginPage loginPage = new LoginPage(driver);
        String   error_msg =   loginPage.loginToVWOLoginInvalidCreds("admin@gmail.com","Quard@1234");

        //3. third will be Assertions            V

        assertThat(error_msg).isNotNull().isNotBlank().isNotEmpty();
        Assert.assertEquals(error_msg,"Your email, password, IP address or location did not match");
        driver.quit();

    }


    @Owner("Nishant")
    @Description("Verify that with valid email , pass , dashboard page is loaded ")
    @Test
    public void testLoginPositiveVWO(){

        WebDriver driver = new ChromeDriver();

        LoginPage loginPage_vwo = new LoginPage(driver);
        loginPage_vwo.loginToVWOLoginValidCreds("nishantroy@testingacademy.com","Quark@1997");
        DashboardPage dashboardPage = new DashboardPage(driver);
        String usernameLoggedIn = dashboardPage.loggerInUserName();

        assertThat(usernameLoggedIn).isNotBlank().isNotNull().isNotEmpty();
        Assert.assertEquals(usernameLoggedIn,"Testingacademy");
        driver.quit();


    }





}

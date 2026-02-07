package com.testingAcademy.tests.vwo.PageObjectModelTC;

import com.testingAcademy.base.CommonToAllTest;
import com.testingAcademy.driver.DriverManager;
import com.testingAcademy.listeners.RetryAnalyzer;
import com.testingAcademy.listeners.ScreenshotListener;
import com.testingAcademy.pages.pageObjectModel.vwo.normal_POM.DashboardPage;
import com.testingAcademy.pages.pageObjectModel.vwo.normal_POM.LoginPage;
import com.testingAcademy.utils.PropertiesReader;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@Listeners(ScreenshotListener.class)
@Test(retryAnalyzer = RetryAnalyzer.class)
public class TestVWOLogin05_TakeScreen_Retry_Prop_improved_POM extends CommonToAllTest {

    //D
    //L



    //V = verification of testcase by assertion

    private static final Logger logger = LogManager.getLogger(TestVWOLogin05_TakeScreen_Retry_Prop_improved_POM.class);

    @Owner("Nishant")
    @Description("Verify that with invalid email ,pass , error message is shown")
    @Test
    public void test_negative_vwo_login(){

        //1. first code will be Driver Manager   D


        //2. second Page Class Code (POM Code)   L
        logger.info("Starting the Testcases pages object model ");

        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        String   error_msg =   loginPage.loginToVWOLoginInvalidCreds(PropertiesReader.readkey("username"),PropertiesReader.readkey("password"));

        //3. third will be Assertions            V

        logger.info("Asserting the valid credentials ");

        assertThat(error_msg).isNotNull().isNotBlank().isNotEmpty();
        Assert.assertEquals(error_msg,PropertiesReader.readkey("error_message"));


    }


    @Owner("Nishant")
    @Description("Verify that with valid email , pass , dashboard page is loaded ")
    @Test
    public void testLoginPositiveVWO(){

        logger.info("Starting the Testcases pages object model ");


        LoginPage loginPage_vwo = new LoginPage(DriverManager.getDriver());
        loginPage_vwo.loginToVWOLoginValidCreds(PropertiesReader.readkey("invalid_username"),PropertiesReader.readkey("invalid_password"));
        DashboardPage dashboardPage = new DashboardPage(DriverManager.getDriver());
        String usernameLoggedIn = dashboardPage.loggerInUserName();

        logger.info("Done the test cases ");

        assertThat(usernameLoggedIn).isNotBlank().isNotNull().isNotEmpty();
        Assert.assertEquals(usernameLoggedIn,PropertiesReader.readkey("expected_username"));



    }





}

package com.testingAcademy.tests.vwo.DataDrivenTesting;

import com.testingAcademy.base.CommonToAllTest;
import com.testingAcademy.driver.DriverManager;
import com.testingAcademy.pages.pageObjectModel.vwo.normal_POM.LoginPage;
import com.testingAcademy.utils.PropertiesReader;
import com.testingAcademy.utilsExcel.UtilExcel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class datadriventesting extends CommonToAllTest {


        private static final Logger logger = LogManager.getLogger(DriverManager.class);



        @Test(dataProvider = "getData")
        public void test_vwo_login(String email, String password) {

            // Page Class Code (POM Code) - 2 - L
            LoginPage loginPage = new LoginPage(DriverManager.getDriver());
            String error_msg = loginPage.loginToVWOLoginInvalidCreds(email,password);

            // Assertions - 3 - V

            logger.info("Asserting the Invalid credentials");

            assertThat(error_msg).isNotNull().isNotBlank().isNotEmpty();
            Assert.assertEquals(error_msg, PropertiesReader.readkey("error_message"));



        }




        @DataProvider
        public Object[][] getData(){
            // READ THE DATA FROM THE EXCEL FILE
            // GIVE THEM IN THE 2D ARRAY
            return UtilExcel.getTestDataFromExcel("sheet1");

        }
    }


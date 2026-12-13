package tests;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test 
    public void validTestCases(){
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        System.out.println("Title of the Page is:" + driver.getTitle());
        assert driver.getTitle().equals("OrangeHRM");


    }
}

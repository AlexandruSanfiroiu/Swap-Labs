package Tests;

import Pages.LoginPage;
import Utils.BaseTests;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTests extends BaseTests {

    @DataProvider(name="invalidAccount")
    public Object[][] invalidAccount(){
        return new Object[][]{
                //username,
                {"locked_out_user", "secret_sauce", "Epic sadface: Sorry, this user has been locked out."},
                {"standard_user", "parola_gresita", "Epic sadface: Username and password do not match any user in this service"},
                {"", "secret_sauce", "Epic sadface: Username is required"},
                {"standard_user", "", "Epic sadface: Password is required"}
        };
    }

    @Test
    public void validUserCanLogin(){
        LoginPage loginPage=new LoginPage(driver);
        driver.get("https://www.saucedemo.com");
        loginPage.writeCredentials("standard_user","secret_sauce");
        loginPage.clickLogin();
        loginPage.openMenu();
        Assert.assertTrue(loginPage.getAssertLoggin().isDisplayed());

    }

    @Test(dataProvider = "invalidAccount")
    public void checkoutFailsWithMissingInfo(String username, String password,String errorMessage){
        LoginPage loginPage=new LoginPage(driver);
        driver.get("https://www.saucedemo.com");
        loginPage.writeCredentials(username, password);
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getAssertError().getText(), errorMessage);

    }
}

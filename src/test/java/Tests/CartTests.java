package Tests;


import Pages.*;
import Utils.BaseTests;
import Utils.TestData;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CartTests extends BaseTests {

  @DataProvider(name = "missingCheckoutData")
  public Object[][] missingCheckoutData(){
      return new Object[][]{
              {"","name","41424","Error: First Name is required"},
              {"name","","432552","Error: Last Name is required"},
              {"name","name2","","Error: Postal Code is required"},
              {"","","","Error : Information is required"}
      };
  }



    @Test
    public void TEST_BUY_PRODUCT(){
        driver.get(TestData.BASE_URL);
        LoginPage loginPage =new LoginPage(driver);
        loginPage.writeCredentials(TestData.VALID_USER,TestData.VALID_PASSWORD);
        loginPage.clickLogin();

        InventoryPage inventoryPage=new InventoryPage(driver);
        inventoryPage.addToCart(TestData.PRODUCT_NAME);
        inventoryPage.openCart();

        new CartPage(driver).checkoutTheCart();

        CheckoutInfoPage checkoutInfoPage=new CheckoutInfoPage(driver);
        checkoutInfoPage.writePersonalInformation(TestData.FIRST_NAME,TestData.LAST_NAME,TestData.POSTAL_CODE);
        checkoutInfoPage.continueTheCheckout();

        CheckoutCompletedPage checkoutCompletedPage=new CheckoutCompletedPage(driver);
        checkoutCompletedPage.finnishCheckout();
        Assert.assertTrue(checkoutCompletedPage.getAssertVerifiedIcon().isDisplayed());
        Assert.assertEquals(checkoutCompletedPage.getAssertSuccessCheckoutText1().getText(), TestData.HEADLINE);
        Assert.assertEquals(checkoutCompletedPage.getAssertSuccessCheckoutText2().getText(), TestData.ORDER_MESSAGE);



    }
    //An bug included
    @Test(dataProvider = "missingCheckoutData")
    public void TEST_BUY_PRODUCT_NEGATIVE(String firstName,String lastName,String postalCode,String errorMessage){
        driver.get(TestData.BASE_URL);
        LoginPage loginPage =new LoginPage(driver);
        loginPage.writeCredentials(TestData.VALID_USER,TestData.VALID_PASSWORD);
        loginPage.clickLogin();

        InventoryPage inventoryPage=new InventoryPage(driver);
        inventoryPage.addToCart(TestData.PRODUCT_NAME);
        inventoryPage.openCart();

        new CartPage(driver).checkoutTheCart();

        CheckoutInfoPage checkoutInfoPage=new CheckoutInfoPage(driver);
        checkoutInfoPage.writePersonalInformation(firstName,lastName,postalCode);
        checkoutInfoPage.continueTheCheckout();

        Assert.assertTrue(checkoutInfoPage.getAssertError().isDisplayed());
        Assert.assertEquals(checkoutInfoPage.getAssertError().getText(), errorMessage);

    }


    @Test
    public void TEST_REMOVE_PRODUCT(){
        driver.get(TestData.BASE_URL);
        LoginPage loginPage =new LoginPage(driver);
        loginPage.writeCredentials(TestData.VALID_USER,TestData.VALID_PASSWORD);
        loginPage.clickLogin();
        InventoryPage inventoryPage=new InventoryPage(driver);
        inventoryPage.addToCart(TestData.PRODUCT_NAME);
        inventoryPage.openCart();
        CartPage cartPage=new CartPage(driver);
             cartPage.removeProduct();
             Assert.assertTrue(cartPage.getAssertProductRemoved().isDisplayed());




    }

}
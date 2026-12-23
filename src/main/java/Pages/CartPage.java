package Pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

   @FindBy(xpath = "//button[contains(text(), 'Remove')]")
   private WebElement removeButton;

    @FindBy(css = "button[id=\"checkout\"]")
    private WebElement checkoutButton;

    @FindBy(css = "a[aria-label=\"Cart, empty\"]")
    private WebElement assertProductRemoved;

    public WebElement getAssertProductRemoved() {
        return assertProductRemoved;
    }


    public void checkoutTheCart(){
        checkoutButton.click();
    }

    public void removeProduct(){
        removeButton.click();
    }



}

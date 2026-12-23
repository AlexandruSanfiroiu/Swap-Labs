package Pages;


import Utils.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class CartPage extends BasePage {


    public CartPage(WebDriver driver){
        super(driver);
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
        click(checkoutButton);
    }

    public void removeProduct(){
        click(removeButton);
    }



}

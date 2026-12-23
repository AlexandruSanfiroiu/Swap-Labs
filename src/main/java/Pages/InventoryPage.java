package Pages;

import Utils.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class InventoryPage extends BasePage {



    public InventoryPage(WebDriver driver){
        super(driver);

    }
    private By productNameSelector(String name){
        return By.xpath("//div[contains(text(), '"+name+"')]");
    }

    @FindBy(css = "button[id=\"add-to-cart\"]")
    private WebElement addProductButton;

    @FindBy(css = "a[data-test=\"shopping-cart-link\"]")
    private WebElement shoppingCartIcon;

    public void openCart(){
        click(shoppingCartIcon);
    }

    public void addToCart(String nameProduct){
       WebElement productButton=driver.findElement(productNameSelector(nameProduct));
        click(productButton);
        click(addProductButton);

    }
}

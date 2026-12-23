package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InventoryPage {
    WebDriver driver;
    WebDriverWait wait;

    public InventoryPage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver,this);

    }
    private By productNameSelector(String name){
        return By.xpath("//div[contains(text(), '"+name+"')]");
    }

    @FindBy(css = "button[id=\"add-to-cart\"]")
    private WebElement addProductButton;

    @FindBy(css = "a[data-test=\"shopping-cart-link\"]")
    private WebElement shoppingCartIcon;

    public void openCart(){
        shoppingCartIcon.click();
    }

    public void addToCart(String nameProduct){
       WebElement productButton=driver.findElement(productNameSelector(nameProduct));
        productButton.click();
        addProductButton.click();

    }
}

package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutCompletedPage {
    WebDriver driver;
    WebDriverWait wait;

    public CheckoutCompletedPage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver,this);
    }

    @FindBy(css = "img[data-test=\"pony-express\"]")
    private WebElement assertVerifiedIcon;

    @FindBy(css = "h2[data-test=\"complete-header\"]")
    private WebElement assertSuccessCheckoutText1;

    @FindBy(css = "div[class=\"complete-text\"]")
    private WebElement assertSuccessCheckoutText2;

    @FindBy(css = "button[id=\"finish\"]")
    private WebElement finnishButton;

    public WebElement getAssertVerifiedIcon() {
        wait.until(ExpectedConditions.visibilityOf(assertVerifiedIcon));
        return assertVerifiedIcon;

    }

    public WebElement getAssertSuccessCheckoutText1() {
        return assertSuccessCheckoutText1;

    }

    public WebElement getAssertSuccessCheckoutText2() {
        return assertSuccessCheckoutText2;

    }

    public void finnishCheckout(){
        finnishButton.click();
    }

}
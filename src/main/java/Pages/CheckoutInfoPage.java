package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutInfoPage {
    WebDriver driver;
    WebDriverWait wait;

    public CheckoutInfoPage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver,this);
    }


    @FindBy(css = "input[id=\"first-name\"]")
    private WebElement firstNameInput;

    @FindBy(css = "input[id=\"last-name\"]")
    private WebElement lastNameInput;

    @FindBy(css = "input[id=\"postal-code\"]")
    private WebElement postalCodeInput;

    @FindBy(css = "input[id=\"continue\"]")
    private WebElement continueButton;

    @FindBy(css = "h3[data-test=\"error\"]")
    private WebElement assertError;


    public WebElement getAssertError() {
        return assertError;
    }



    public void writePersonalInformation(String firstName,String lastName,String postalCode){

        firstNameInput.sendKeys(firstName);
        lastNameInput.sendKeys(lastName);
        postalCodeInput.sendKeys(postalCode);
    }

    public void continueTheCheckout(){
        continueButton.click();
    }





}

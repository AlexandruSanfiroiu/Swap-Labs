package Pages;

import Utils.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class CheckoutInfoPage extends BasePage {


    public CheckoutInfoPage(WebDriver driver){
        super(driver);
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

        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(postalCodeInput, postalCode);
    }

    public void continueTheCheckout(){
        click(continueButton);
    }





}

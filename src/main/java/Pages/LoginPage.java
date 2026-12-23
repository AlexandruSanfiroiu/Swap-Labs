package Pages;

import Utils.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;



public class LoginPage extends BasePage{


    public LoginPage(WebDriver driver){
        super(driver);
    }

   @FindBy(css = "input[id=\"user-name\"]")
    private WebElement usernameInput;

    @FindBy(css = "input[id=\"password\"]")
    private WebElement passwordInput;

    @FindBy(css = "input[id=\"login-button\"]")
    private WebElement loginButton;

    @FindBy(xpath = "(//div[@id=\"menu_button_container\"]//button)[1]")
    private WebElement menuButton;

    @FindBy(css = "a[id=\"logout_sidebar_link\"]")
    private WebElement assertLoggin;

    @FindBy(css = "h3[data-test=\"error\"]")
    private WebElement assertError;

    public WebElement getAssertLoggin() {
        wait.until(ExpectedConditions.visibilityOf(assertLoggin));
        return assertLoggin;

    }

    public WebElement getAssertError(){
        wait.until(ExpectedConditions.visibilityOf(assertError));
        return assertError;

    }



    public void writeCredentials(String username, String password){
        type(usernameInput,username);
        type(passwordInput,password);

    }

    public void openMenu(){
        click(menuButton);

    }

    public void clickLogin(){
        click(loginButton);

    }

}

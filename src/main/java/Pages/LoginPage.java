package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage
{
    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver,this);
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
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);

    }

    public void openMenu(){
        menuButton.click();

    }

    public void clickLogin(){
        loginButton.click();

    }

}

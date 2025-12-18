package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage {
    private WebDriver driver;
    private By loginUsernameField = By.id("username");
    private By loginPasswordField = By.id("password");
    private By loginButton = By.name("login");
    private By registerUsernameField = By.id("reg_username");
    private By registerEmailField = By.id("reg_email");
    private By registerPasswordField = By.id("reg_password");
    private By registerButton = By.name("register");

    public AccountPage(WebDriver driver){
        this.driver = driver;
    }

    //Setting credentials for logging in and clicking login button
    public void setLoginUsername(String username){
        driver.findElement(loginUsernameField).sendKeys(username);
    }
    public void setLoginPassword(String password){
        driver.findElement(loginPasswordField).sendKeys(password);
    }
    public LoggedinPage clickLoginButton(){
        driver.findElement(loginButton).click();
        return new LoggedinPage(driver);
    }

    //Setting credentials for registering and clicking registering button
    public void setRegisterUsernameField(String username){
        driver.findElement(registerUsernameField).sendKeys(username);
    }
    public void setRegisterEmailField(String email){
        driver.findElement(registerEmailField).sendKeys(email);
    }
    public void setRegisterPassword(String password){
        driver.findElement(registerPasswordField).sendKeys(password);
    }
    public LoggedinPage clickRegisterButton(){
        driver.findElement(registerButton).click();
        return new LoggedinPage(driver);
    }


}

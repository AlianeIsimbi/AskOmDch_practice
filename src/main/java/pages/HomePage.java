package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    private By accountLink = By.linkText("Account");
    private By store = By.linkText("Store");

    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    public AccountPage clickAccountLink(){
        driver.findElement(accountLink).click();
        return new AccountPage(driver);
    }
    public SearchPage clickToSearch(){
        driver.findElement(store).click();
        return new SearchPage(driver);
    }




}

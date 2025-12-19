package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoggedinPage {
    private WebDriver driver;
    private By text = By.linkText("Dashboard");

    public LoggedinPage(WebDriver driver){
        this.driver = driver;
    }
    public String getConfirmationText(){
        return driver.findElement(text).getText();
    }
}

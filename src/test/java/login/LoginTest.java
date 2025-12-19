package login;

import baseTest.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest(){
        var clickLogin = homePage.clickAccountLink();
        clickLogin.setLoginUsername("Tester1551");
        clickLogin.setLoginPassword("testing123");

        var loggedinPage = clickLogin.clickLoginButton();
        String text = loggedinPage.getConfirmationText();
        assertTrue(text.contains("Dashboard"), "Failed to login");

    }
}

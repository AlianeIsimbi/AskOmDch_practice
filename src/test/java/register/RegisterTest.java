package register;

import baseTest.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class RegisterTest extends BaseTest {

    @Test
    public void registerTest(){
        var clickRegister = homePage.clickAccountLink();
        clickRegister.setRegisterUsernameField("Tester1551");
        clickRegister.setRegisterEmailField("new79@yopmail.com");
        clickRegister.setRegisterPassword("testing123");

        var registeredPage = clickRegister.clickRegisterButton();
        String text=registeredPage.getConfirmationText();
        assertTrue(text.contains("Dashboard"), "Failed to register");

    }
}

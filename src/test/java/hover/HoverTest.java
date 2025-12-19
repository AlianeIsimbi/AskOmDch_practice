package hover;

import baseTest.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.testng.Assert.assertEquals;

public class HoverTest extends BaseTest {

    @Test
    public void hoverTest(){
        var search = homePage.clickToSearch();
        search.setname("Anchor Bracelet");
        var details=search.clickToExpand();
        var hover=details.addToCart();
        hover.hoverOverCart();
        String text = hover.getText();
        assertEquals(text,"VIEW CART", "Hovering failed");

    }
}

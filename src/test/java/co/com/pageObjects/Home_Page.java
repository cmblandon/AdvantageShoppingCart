package co.com.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Home_Page extends BasePage {

    @FindBy(id = "menuUser")
    private WebElement menuUsers;

    public Home_Page(WebDriver driver) {
        super(driver);
    }

    public void MenuUser() {
        waitForElementToAppear(By.id("menuUser"));
        this.menuUsers.click();
    }
}

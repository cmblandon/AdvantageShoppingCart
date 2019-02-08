package co.com.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Registration_Page extends  BasePage {

    @FindBy(name = "usernameRegisterPage")
    private WebElement userName;

    @FindBy(name = "emailRegisterPage")
    private WebElement userEmail;

    @FindBy(name = "passwordRegisterPage")
    private WebElement userPassword;

    @FindBy(name = "confirm_passwordRegisterPage")
    private WebElement confirmPassword;

    @FindBy(name = "i_agree")
    private WebElement termsAndConditions;

    @FindBy(id = "register_btnundefined")
    private WebElement registerButton;

    public Registration_Page(WebDriver driver) {
        super(driver);
    }

    //Fill account details
    public void setUserName(String username) {
        waitForElementToAppear(By.name("usernameRegisterPage"));
        this.userName.sendKeys(username);
    }

    public void setUserEmail(String email) {
        waitForElementToAppear(By.name("emailRegisterPage"));
        this.userEmail.sendKeys(email);
    }

    public void setTermsAndConditions() {
        waitForElementToAppear(By.name("i_agree"));
        if (!termsAndConditions.isSelected()) {
            this.termsAndConditions.click();
        } else {
            setRegisterButton();
        }
    }

    public void setRegisterButton() {
        waitForElementToBeClickable(By.id("register_btnundefined"));
        this.registerButton.click();
    }
}

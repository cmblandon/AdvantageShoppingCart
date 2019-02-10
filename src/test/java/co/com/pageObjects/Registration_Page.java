package co.com.pageObjects;

import co.com.utils.GenerateRamdomString;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Registration_Page extends BasePage {

    @FindBy(name = "usernameRegisterPage")
    private WebElement userName;

    @FindBy(name = "emailRegisterPage")
    private WebElement userEmail;

    @FindBy(name = "passwordRegisterPage")
    private WebElement userPassword;

    @FindBy(name = "confirm_passwordRegisterPage")
    private WebElement confirmPassword;

    @FindBy(name = "first_nameRegisterPage")
    private WebElement firstName;

    @FindBy(name = "last_nameRegisterPage")
    private WebElement lastName;

    @FindBy(name = "phone_numberRegisterPage")
    private WebElement phoneNumber;

    @FindBy(name = "countryListboxRegisterPage")
    private WebElement country;

    @FindBy(name = "cityRegisterPage")
    private WebElement city;

    @FindBy(name = "addressRegisterPage")
    private WebElement address;

    @FindBy(name = "state_/_province_/_regionRegisterPage")
    private WebElement province;

    @FindBy(name = "postal_codeRegisterPage")
    private WebElement postalCode;

    @FindBy(name = "i_agree")
    private WebElement termsAndConditions;

    @FindBy(id = "register_btnundefined")
    private WebElement registerButton;

    public Registration_Page(WebDriver driver) {
        super(driver);
    }

    //Fill ACCOUNT DETAILS
    public void setUserName() {
        waitForElementToAppear(By.name("usernameRegisterPage"));
        this.userName.sendKeys(GenerateRamdomString.userName(1));
    }

    public void setUserEmail() {
        waitForElementToAppear(By.name("emailRegisterPage"));
        this.userEmail.sendKeys(GenerateRamdomString.randomAlphaNumeric(1));
    }

    public void setUserPassword(String password) {
        waitForElementToAppear(By.name("passwordRegisterPage"));
        this.userPassword.sendKeys(password);
    }

    public void setConfirmPassword(String confirm_password) {
        waitForElementToAppear(By.name("confirm_passwordRegisterPage"));
        this.confirmPassword.sendKeys(confirm_password);
    }

    //Fill PERSONAL DETAILS
    public void setFirst_name(String first_name) {
        waitForElementToAppear(By.name("first_nameRegisterPage"));
        this.firstName.sendKeys(first_name);
    }

    public void setLastName(String last_name) {
        waitForElementToAppear(By.name("last_nameRegisterPage"));
        this.lastName.sendKeys(last_name);
    }

    public void setPhoneNumber(String phone_number) {
        waitForElementToAppear(By.name("phone_numberRegisterPage"));
        this.phoneNumber.sendKeys(phone_number);
    }

    public void setCountry(String country) {
        waitForElementToAppear(By.name("countryListboxRegisterPage"));
        this.country.sendKeys(country);
    }

    public void setCity(String city) {
        waitForElementToAppear(By.name("cityRegisterPage"));
        this.city.sendKeys(city);
    }

    public void setAddress(String address) {
        waitForElementToAppear(By.name("addressRegisterPage"));
        this.address.sendKeys(address);
    }

    public void setProvince(String province) {
        waitForElementToAppear(By.name("state_/_province_/_regionRegisterPage"));
        this.province.sendKeys(province);
    }

    public void setPostalCode(String postal_code) {
        waitForElementToAppear(By.name("postal_codeRegisterPage"));
        this.postalCode.sendKeys(postal_code);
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

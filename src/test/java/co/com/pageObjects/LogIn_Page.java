package co.com.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogIn_Page extends BasePage {

    @FindBy(linkText = "CREATE NEW ACCOUNT")
    private WebElement registrationLink;

    public LogIn_Page(WebDriver driver) {
        super(driver);
    }

    private static WebElement element = null;

    public static void Usuario(WebDriver driver, String usuario) throws InterruptedException {
        element = driver.findElement(By.xpath(""));
        element.sendKeys(usuario);
    }

    public static void Password(WebDriver driver, String password) throws InterruptedException {
        element = driver.findElement(By.xpath(""));
        element.sendKeys(password);
    }

    public static void botonSignIn(WebDriver driver) throws InterruptedException {
        element = driver.findElement(By.xpath(""));
        element.click();
    }

    public static void checkRemberMe(WebDriver driver, String valor) throws InterruptedException {
        //Si es TRUE  hay que seleccionarlo sino no se seleciona
        if (valor == "TRUE") {
            if (driver.findElement(By.xpath("input")).getAttribute("checked") != null) {
            } else {
                driver.findElement(By.xpath("input")).click();
            }
        } else if (valor == "FALSE") {

        } else {

        }
    }

    public static void linkForgotPass(WebDriver driver) throws InterruptedException {
        element = driver.findElement(By.xpath(""));
        element.click();
    }

    public void LinkCreateNewAccount() {
        waitForElementToAppear(By.linkText("CREATE NEW ACCOUNT"));
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", this.registrationLink);
    }
}

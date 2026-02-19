package AP_Invoice_Creation;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;



public class POM_Page_Login {

    WebDriver driver;

    // Constructor
    public POM_Page_Login(WebDriver driver) {
        this.driver = driver;
    }

    // Locators and Actions
    By loginId = By.name("loginID");
    By password = By.name("password");
    By subscriberId = By.name("subscriberID");
    By loginButton = By.name("submitLogin");
    By serachglassicon = By.xpath("//img[@onclick='ShowCompSearch()']");
    By companyframe = By.id("_dlgOpenerIframe1");
    By radioButton = By.id("radio2");
    By entervalue= By.id("InputValue");
    By okbutton= By.id("btnOK");

    public void enterLoginId(String userId) {
        driver.findElement(loginId).sendKeys(userId);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void enterSubscriberId(String subId) {
        driver.findElement(subscriberId).sendKeys(subId);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }
   
    public void clickChangeComIconButton() {
        driver.findElement(serachglassicon).click();
    }
   
    public void selectRadioButton() {
    			driver.findElement(radioButton).click();
    }
    public void enterValueInCompanySearch(String value) {
		driver.findElement(entervalue).sendKeys(value);
	}
    public void clickOkButton() {
    			driver.findElement(okbutton).click();
    }
    
    public void switchToCompanyFrame(String companyframe) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(companyframe));

        System.out.println("Switched to frame - " + companyframe.toString());
    }
    
    }
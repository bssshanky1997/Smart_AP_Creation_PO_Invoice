package AP_Invoice_Creation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BSS_Login_Application {

    WebDriver driver;
    POM_Page_Login loginPage;
    POM_AP_Invoice_Page apInvoicePage;
  
    @BeforeClass
    public void setUp() {
  
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
     
        driver.get("https://uat.birchstreetsystems.com/j4/default.jsp");
 
        loginPage = new POM_Page_Login(driver);
       
    }

    @Test(priority = 1)
    public void loginTest() throws InterruptedException {
     
        Thread.sleep(500); 
        loginPage.enterLoginId("bss_shpandey");
        loginPage.enterPassword("Reset1234");
        loginPage.enterSubscriberId("641");
        loginPage.clickLoginButton();
        Thread.sleep(10000);
        driver.switchTo().defaultContent();
        loginPage.clickChangeComIconButton();
        Thread.sleep(1000);
        driver.switchTo().defaultContent();
        loginPage.switchToCompanyFrame("_dlgOpenerIframe1");
		Thread.sleep(1000);
		loginPage.selectRadioButton();
		loginPage.enterValueInCompanySearch("2");
		loginPage.clickOkButton();
		Thread.sleep(1000);
        
    }
    @Test(priority = 2)
    public void ApInvoicePage() throws InterruptedException {
		apInvoicePage = new POM_AP_Invoice_Page(driver);
		driver.switchTo().defaultContent();
		apInvoicePage.clickQuickLink();
		apInvoicePage.clickAPInvoiceLink();
		apInvoicePage.clickCreateAPInvoiceButton();
		Thread.sleep(1000);
		apInvoicePage.clickCreateAPInvoiceOption();
		Thread.sleep(2000);
		// Scroll to bottom of page	
		 driver.switchTo().defaultContent();
		 WebElement scrollElement = driver.findElement(By.id("APINVOICE_HEADER-SUPPLIER_COMPANY_ID"));
		apInvoicePage.scrollDownMultipleTimes(scrollElement);
		// Now on AP Invoice Creation Page
		Thread.sleep(2000);
		apInvoicePage.enterInvoiceNumber("INV105");
		apInvoicePage.Invoice_date();
		Thread.sleep(2000);
	    apInvoicePage.enterPONumber("P3222588");
	    Thread.sleep(9000);
	    apInvoicePage.subtotalField();
	    apInvoicePage.enterSubTotalAmount("1500");
	    Thread.sleep(2000);
	    apInvoicePage.clickSaveButton();
	    Thread.sleep(2000);
	    apInvoicePage.popup_alert();
	    apInvoicePage.editButton();
	    apInvoicePage.clickSerachforRecievingHyperlink();
	    Thread.sleep(2000);
	    apInvoicePage.selectPOFromList();
	    Thread.sleep(2000);
	    apInvoicePage.clickSelectButton();
	    Thread.sleep(2000);
	    apInvoicePage.clickSaveButton1();
	    Thread.sleep(5000);
	    apInvoicePage.popup_alert1();
	    Thread.sleep(5000);
	   apInvoicePage.printstatus();
	   
	
		
	}
}

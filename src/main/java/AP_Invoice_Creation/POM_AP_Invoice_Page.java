package AP_Invoice_Creation;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class POM_AP_Invoice_Page {
	
	    WebDriver driver;

	    // Constructor
	    public POM_AP_Invoice_Page(WebDriver driver) {
	        this.driver = driver;
	    }
	    

	    // Locators and Actions
	    By QuickLink = By.id("quickLinks1");
	    By APInvoiceLink = By.xpath("//button[normalize-space(text())='AP Invoice']");
	    By createAPInvoiceButton = By.id("createNewInvoiceDropdown");
	    By createAPInvoiceOption = By.xpath("//a[normalize-space(text())='Create From Scratch']");
	    // AP Invoice Creation Page Elements can be added here
	    By InvoiceNumberField = By.id("APINVOICE_HEADER-SUPPLIER_INVOICE_NUMBER");
	    By invoiceDateField = By.id("APINVOICE_HEADER-INVOICE_DATE");
	    By poNumberField = By.id("APINVOICE_HEADER-PO_REFERENCE");
	    By subTotalField = By.id("APINVOICE_HEADER-PAPER_SUBTOTAL_TRX_AMT");
	    By SaveButton = By.id("Save-btn");
	    By EditButton = By.id("Edit-btn");
	    By serachforRecievingHyperlink=By.id("poreczoom_zoom");
	    By Poselection= By.xpath("//span[@class='ag-cell-value']");
	    By selectbutton= By.xpath("//button[@type='button' and text()='Select']");
	    By savebutton1= By.id("Save-btn");
	    By printstatus= By.id("APINVOICE_HEADER-STATUS");
	    
	    //Actions
	    public void clickQuickLink() {
	        driver.findElement(QuickLink).click();
	    }
	    public void clickAPInvoiceLink() {
	        driver.findElement(APInvoiceLink).click();
	    }
	    public void clickCreateAPInvoiceButton() {
	        driver.findElement(createAPInvoiceButton).click();
	    }
	    public void clickCreateAPInvoiceOption() {
	        driver.findElement(createAPInvoiceOption).click();
	    }
	    
	    // AP Invoice Creation Page Actions can be added here
	    public void enterInvoiceNumber(String invoiceNumber) {
	        driver.findElement(InvoiceNumberField).sendKeys(invoiceNumber);
	    }
	    // Scroll to bottom of page
	    public void scrollDownMultipleTimes(WebElement scrollElement) {
	    	
	    	JavascriptExecutor js = (JavascriptExecutor) driver;
	    	js.executeScript("arguments[0].scrollIntoView(true);", scrollElement);

             
	        }
	    
	    public void scrolldown()
	    {
	    	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'}");
	    }
	    
	    public void Invoice_date() {
	    	// Get today's date
	        LocalDate today = LocalDate.now();

	        // Format the date as required by your application
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
	        String todayDate = today.format(formatter);

	        // Enter today's date
	        driver.findElement(invoiceDateField).clear();
	        driver.findElement(invoiceDateField).sendKeys(todayDate);

	        // Press Enter
	        driver.findElement(invoiceDateField).sendKeys(Keys.ENTER);
	    }
	    public void enterPONumber(String poNumber) {
	    	
	 	   driver.findElement(poNumberField).sendKeys(poNumber);
       }
	    public void subtotalField() {
	    	
	 	  driver.findElement(subTotalField).clear();
	    }
	   
	    public void enterSubTotalAmount(String amount) {
	    	
	 	    driver.findElement(subTotalField).sendKeys(amount);
	    }
	    public void clickSaveButton() {
	    	
	 	   driver.findElement(SaveButton).click();
	    }
	    
	    public void popup_alert() {

         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
          Alert alert = wait.until(ExpectedConditions.alertIsPresent());
          System.out.println("Alert text: " + alert.getText()); // Optional: log it
           alert.accept(); 

	    }
	    public void editButton() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.elementToBeClickable(EditButton));
	 	   driver.findElement(EditButton).click();	
	    }
	    
	    public void clickSerachforRecievingHyperlink() {
	    	
	 	   driver.findElement(serachforRecievingHyperlink).click();
		}
	    public void selectPOFromList() {
	    	try {
		    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    wait.until(ExpectedConditions.elementToBeClickable(Poselection));
		 	   driver.findElement(Poselection).click();
		 	   	    	}catch(Exception e) {
		    		System.out.println("PO is not present: " + e.getMessage());
		 	   	    	}
	    }

	    public void clickSelectButton() {
	        try {
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(selectbutton));
	            btn.click();
	        } catch (org.openqa.selenium.TimeoutException e) {
	            System.out.println("Select button not available");
	        } catch (Exception e) {
	            System.out.println("Error clicking Select button: " + e.getMessage());
	        }
	    }

	    public void clickSaveButton1() {
	        try {
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(savebutton1));
	            btn.click();
	        } catch (org.openqa.selenium.TimeoutException e) {
	            System.out.println("Save button not available");
	        } catch (Exception e) {
	            System.out.println("Error clicking Save button: " + e.getMessage());
	        }
	    }
	    
	    public void popup_alert1() {
          try {
	         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	          Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	          System.out.println("Alert text: " + alert.getText()); // Optional: log it
	           alert.accept();
	    }catch (TimeoutException e) {
			System.out.println("No alert present to accept.");
	    }
	    }
	    
	        public void printstatus() {
	        	String status = driver.findElement(printstatus).getText();
	        	System.out.println("The status of the Invoice is: " + status);
	    	
	    }
	    }
			





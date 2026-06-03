package objectRepository;

import java.awt.print.PageFormat;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtilities.WebDriverUtitlity;

public class FlightBookingPage extends WebDriverUtitlity {

	public FlightBookingPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "txtMobileNo")
	WebElement mobileNumber;

	@FindBy(id = "txtEmail")
	WebElement email;

	@FindBy(id = "ddltitleAdult0")
	WebElement selectTitle;

	@FindBy(id = "txtfirstNameAdult0")
	WebElement firstName;

	@FindBy(id = "txtlastNameAdult0")
	WebElement lastName;

	@FindBy(id = "ddlgenderAdult0")
	WebElement selectGender;

	@FindBy(id = "chk-FlexiCancel2")
	WebElement termsCondition;

	@FindBy(xpath = "//button[@aria-label='Choose date']")
	WebElement dateofBirthButton;

	@FindBy(xpath = "//button[text() = 'Proceed To Pay']")
	WebElement proceedButton;

	public void selectDateOfBirth(String year, String month, String date) throws InterruptedException {
		dateofBirthButton.click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text() =" + "'" + year + "'" + "]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text() =" + "'" + month + "'" + "]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text() =" + "'" + date + "'" + "]")).click();
	}

	public void fillData() throws InterruptedException {
		mobileNumber.sendKeys("9876543241");
		email.sendKeys("abc@gmail.com");
		selectByVisibleText(selectTitle, "Mr");
		firstName.sendKeys("Aditya");
		lastName.sendKeys("sharma");
		selectByVisibleText(selectGender, "Male");
		selectDateOfBirth("2007", "Feb", "16");
//		Thread.sleep(1000);
//		termsCondition.click();
		proceedButton.click();

	}
}

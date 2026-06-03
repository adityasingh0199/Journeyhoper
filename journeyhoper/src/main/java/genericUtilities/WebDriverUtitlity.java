package genericUtilities;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtitlity {

	public WebDriver driver;
	WebDriverWait wait;
	Actions action;

	public WebDriverUtitlity(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		action = new Actions(driver);
	}

	public void waitUntilElementisVisible(WebElement element) {

		wait.until(ExpectedConditions.visibilityOf(element));

	}

	public void waitUnitlAllElementsisVisible(List<WebElement> elements) {
		wait.until(ExpectedConditions.visibilityOfAllElements(elements));
	}

	public void scrollTOElement(WebElement element) {
		action.scrollToElement(element).perform();
	}

	public void maximize() {
		driver.manage().window().maximize();
	}

	public void getUrl(String url) {
		driver.get(url);
	}

	public void implicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
	}

	public void selectByVisibleText(WebElement selectElement, String option) {
		Select select = new Select(selectElement);
		select.selectByVisibleText(option);
	}

}

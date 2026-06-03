package objectRepository;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtilities.WebDriverUtitlity;

public class SearchFlightPage extends WebDriverUtitlity {

	WebDriver driver;

	public SearchFlightPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);

		this.driver = driver;

	}

	@FindBy(css = ".flight-trpact img")
	List<WebElement> allFlightImg;

	@FindBy(xpath = "//button[text() = 'Book Now']")
	List<WebElement> allBookNowButton;

	public void selectFlight(String airlinesName) {
		waitUnitlAllElementsisVisible(allFlightImg);
		waitUnitlAllElementsisVisible(allBookNowButton);
		System.out.println("wefefew");
		int i = 0;
		for (WebElement img : allFlightImg) {
			if (img.getDomAttribute("alt").contains(airlinesName)) {
				scrollTOElement(allBookNowButton.get(i));
				allBookNowButton.get(i).click();
				break;

			}
			i++;
		}
	}

}

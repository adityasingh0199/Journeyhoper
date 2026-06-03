package objectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtilities.WebDriverUtitlity;

public class FlightPage extends WebDriverUtitlity {

	public FlightPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "input[placeholder= 'Departure Airport']")
	private WebElement departureInput;

	@FindBy(css = "input[placeholder= 'Destination Airport']")
	private WebElement destinationInput;

	@FindBy(xpath = "//button[text() = 'Search Flights']")
	private WebElement searchButton;

	@FindBy(css = ".dropDown li .iataCode")
	private List<WebElement> allCity;
	
	@FindBy(xpath = "//button[text() = 'One Way' ]")
	private WebElement onewayButton;
	
	public void clickonOneWay() {
		onewayButton.click();
	}

	public void searchCityForDeparture(String countryCode) {

		departureInput.click();
		for (WebElement city : allCity) {
			if (city.getText().equals(countryCode)) {
				city.click();
				break;
			}
		}

	}

	public void searchCityForDestination(String countryCode) {

		destinationInput.click();
		for (WebElement city : allCity) {
			if (city.getText().equals(countryCode)) {
				city.click();
				break;
			}
		}

	}

	public WebElement getDepartureInput() {
		return departureInput;
	}

	public WebElement getDestinationInput() {
		return destinationInput;
	}

	public WebElement getSearchButton() {
		return searchButton;
	}

}

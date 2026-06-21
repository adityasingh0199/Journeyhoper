package com.journeyhopper.flightbooking;

//import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.PageFactory;

import objectRepository.FlightBookingPage;
import objectRepository.FlightPage;
import objectRepository.SearchFlightPage;

public class Booking_Test {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		// Pom Class
		FlightPage flight = new FlightPage(driver);
		SearchFlightPage book = new SearchFlightPage(driver);
		FlightBookingPage flightBook = new FlightBookingPage(driver);

		flight.maximize();

		flight.implicitWait();

		flight.getUrl("https://www.journeyhoper.com/");

		flight.clickonOneWay();

		flight.searchCityForDeparture("DEL");

		flight.searchCityForDestination("BOM");

		flight.getSearchButton().click();

		book.selectFlight("IndiGo");

		flightBook.fillData();

		if (driver.getPageSource().contains("Choose Payment Gateway")) {
			System.out.println("Pass");

		} else {
			System.out.println("fail");
		}

	}

}

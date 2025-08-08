package com.RedBus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationAssignment {

	public static void main(String[] args) {

		ChromeOptions chromOptions = new ChromeOptions();
		chromOptions.addArguments("--start-maximized");

//		Launch the browser!!! Chrome
		WebDriver driver = new ChromeDriver(chromOptions);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

//		Visit https://www.redbus.in  website!!
		driver.get("https://www.redbus.in");
		driver.manage().window().maximize();
		By sourceButtonLocator = By.xpath("//div[contains(@class,\"srcDestWrapper\") and @role ='button']");

		WebElement sourceButton = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceButtonLocator));
		sourceButton.click();

		By searchSuggestionSectionLocator = By.xpath("//div[contains(@class,\"searchSuggestionWrapper\")]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestionSectionLocator));

		selectLocation(driver, wait, "Mumbai"); // From Location
		selectLocation(driver, wait, "Pune"); // To Location

		By searchButtonLocator = By.xpath("//button[contains(@class,\"searchButtonWrapper\")]");
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
		searchButton.click();

		By primoButtonLocator = By.xpath("//div[contains(text(),\"Primo Bus\")]");
		WebElement primoButton = wait.until(ExpectedConditions.elementToBeClickable(primoButtonLocator));
		primoButton.click();

		By tuppleWrapperLocator = By.xpath("//li[contains(@class,\"tupleWrapper\")] ");
		By busesNameLocator = By.xpath(".//div[contains(@class,\"travelsName\")] ");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));

		By eveningButtonLocator = By.xpath("//div[contains(text(),\"18:00-24:00 \")]");
		WebElement eveningButton = wait.until(ExpectedConditions.elementToBeClickable(eveningButtonLocator));
		eveningButton.click();

		By subTitleLocator = By.xpath("//span[contains(@class,\"subtitle\")]");
		WebElement subTitle = null;

		if (wait.until(ExpectedConditions.textToBePresentInElementLocated(subTitleLocator, "buses"))) {
			subTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(subTitleLocator));
		}
		System.out.println(subTitle.getText());

		JavascriptExecutor js = (JavascriptExecutor) driver;

		while (true) { // Lazy loading

			List<WebElement> rowList = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
			List<WebElement> endOfList = driver.findElements(By.xpath("//span[contains(text(),\"End of list\")] "));

			if (!endOfList.isEmpty()) {
				break;
			}
			js.executeScript("arguments[0].scrollIntoView({behavior:'smooth'})", rowList.get(rowList.size() - 2));

		}
		List<WebElement> rowList = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
		for (WebElement row : rowList) {
			String busName = row.findElement(busesNameLocator).getText();
			System.out.println(busName);
		}

		System.out.println("Total Number of Buses Loaded with Primo and Eveninig filter: " + rowList.size());
	}

	public static void selectLocation(WebDriver driver, WebDriverWait wait, String loctaionData) {
		WebElement searchTextBoxElement = driver.switchTo().activeElement();
		searchTextBoxElement.sendKeys(loctaionData);

		By searchCategoryLocator = By.xpath("//div[contains(@class, \"searchCategory\")]");
		List<WebElement> searchList = wait
				.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategoryLocator, 2));

		WebElement locationSearchResult = searchList.get(0);

		By locationNameLocator = By.xpath(".//div[contains(@class,\"listHeader\")]");
		List<WebElement> locationList = locationSearchResult.findElements(locationNameLocator);

		for (WebElement location : locationList) {
			String lName = location.getText();

			if (lName.equalsIgnoreCase(loctaionData)) {
				location.click();
				break;
			}

		}
	}
}

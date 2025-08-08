package com.RedBus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.bytebuddy.asm.Advice.AllArguments;

public class RedBusAutomationAssignment2 {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions chromOptions = new ChromeOptions();
		chromOptions.addArguments("--start-maximized");

//		Launch the browser!!! Chrome

		WebDriver driver = new ChromeDriver(chromOptions);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

//		Visit https://www.redbus.in  website!!
		driver.get("https://www.redbus.in");
		driver.manage().window().maximize();
		By sourceButtonLocator = By.xpath("(//div[contains(@class,\"srcDestWrapper\") and @role ='button'])[1]");

		WebElement sourceButton = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceButtonLocator));
//		 WebElement sourceButton = driver.findElement(sourceButtonLocator);
		sourceButton.click();

//		 Thread.sleep(3000);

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
		Thread.sleep(4000);
		
		By eveningButtonLocator = By.xpath("//div[contains(text(),\"18:00-24:00 \")]");
		WebElement eveningButton = wait.until(ExpectedConditions.elementToBeClickable(eveningButtonLocator));
		eveningButton.click();

		By subTitleLocator = By.xpath("//span[contains(@class,\"subtitle\")]");
		WebElement subTitle = null;

		if (wait.until(ExpectedConditions.textToBePresentInElementLocated(subTitleLocator, "buses"))) {
			subTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(subTitleLocator));
		}
		System.out.println(subTitle.getText());
//		Thread.sleep(6000);
//		driver.quit();

		By tuppleWrapperLocator = By.xpath("//li[contains(@class,\"tupleWrapper\")] "); // Found the Row Loctor

		By busesNameLocator = By.xpath(".//div[contains(@class,\"travelsName\")] "); // Bus Name Locator
//		List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
//		Initially there will be a set of rows present! rowList---->10
//		System.out.println("Total Number of Rows: "+rowList.size());            //10

//		for(WebElement row : rowList) {
//			Traverse each row one by one!!!
//			System.out.println(row.findElement(busesNameLocator).getText());    // Chaining of WebElement
		// First 10 buses will be printed!!!

//		How to Scroll in Selenium WebDriver!!!
//		Next Set of Buses we need to Scroll down to 3rd Last Element
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		 js.executeScript("arguments[0].scrollIntoView({behaviour:'smooth'})", rowList.get(rowList.size()-3));

//	Thread.sleep(3000);

//		 List<WebElement> newRowList = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tuppleWrapperLocator, rowList.size()));
//		 System.out.println("Total Number of Buses: "+newRowList.size());
//		 

		while (true) { // Lazy loading
//			Get the rows from the page!!!
			List<WebElement> rowList = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuppleWrapperLocator));
			List<WebElement> endOfList = driver.findElements(By.xpath("//span[contains(text(),\"End of list\")] "));

			if (!endOfList.isEmpty()) {
				break;
			}
			js.executeScript("arguments[0].scrollIntoView({behaviour:'smooth'})", rowList.get(rowList.size() - 3));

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

//		System.out.println(searchList.size());

		WebElement locationSearchResult = searchList.get(0);

//		Chaining of WebElements 
		By locationNameLocator = By.xpath(".//div[contains(@class,\"listHeader\")]");
		List<WebElement> locationList = locationSearchResult.findElements(locationNameLocator);
//		System.out.println(locationList.size());

		for (WebElement location : locationList) {
			String lName = location.getText();

			if (lName.equalsIgnoreCase(loctaionData)) {
				location.click();
				break;
			}

		}
	}
}

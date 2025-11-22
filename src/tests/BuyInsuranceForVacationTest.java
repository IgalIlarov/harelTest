package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.ChooseTravelDatesPage;
import pageObjects.MainInsurancePage;
import pageObjects.SelectDestinationPage;

public class BuyInsuranceForVacationTest {
    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://digital.harel-group.co.il/travel-policy");
    }

    @Test
    public void tc01_clickToFirstTimePurchaseButton() {
        MainInsurancePage MainInsurancePage = new MainInsurancePage(driver);
        MainInsurancePage.clickToFirstTimePurchaseButton();
    }

    @Test
    public void tc02_selectEurope() {
        SelectDestinationPage SelectDestinationPage = new SelectDestinationPage(driver);
        SelectDestinationPage.selectEurope();
    }

    @Test
    public void tc03_clickSelectTravelDates() {
        SelectDestinationPage SelectDestinationPage = new SelectDestinationPage(driver);
        SelectDestinationPage.clickSelectTravelDates();
    }

    @Test
    public void tc04_selectDepartureDate() {
        ChooseTravelDatesPage ChooseTravelDatesPage = new ChooseTravelDatesPage(driver);
        ChooseTravelDatesPage.selectDepartureDate();
    }

    @Test
    public void tc05_selectReturnDate() {
        ChooseTravelDatesPage ChooseTravelDatesPage = new ChooseTravelDatesPage(driver);
        ChooseTravelDatesPage.selectReturnDate();
    }

    @Test
    public void tc06_passengerDetails() {
        ChooseTravelDatesPage ChooseTravelDatesPage = new ChooseTravelDatesPage(driver);
        ChooseTravelDatesPage.passengerDetails();
        Assert.assertTrue(ChooseTravelDatesPage.isPassengerDetailsPage());
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}

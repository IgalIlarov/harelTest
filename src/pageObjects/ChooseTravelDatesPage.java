package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.LocalDate;

public class
ChooseTravelDatesPage extends BasePage{
    @FindBy(css = "[data-hrl-bo=\"total-days\"]")
    private WebElement TotalDaysLocator;
    @FindBy(css = "#nextButton>.MuiButton-label")
    private WebElement NextToPassengersDetails;
    @FindBy(css = "[data-hrl-bo=\"screen_title\"]")
    private WebElement ScreenTitle;

    public ChooseTravelDatesPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String getTargetDateStr(int daysFromToday) {
        LocalDate targetDate = LocalDate.now().plusDays(daysFromToday);
        int day = targetDate.getDayOfMonth();
        int month = targetDate.getMonthValue();
        int year = targetDate.getYear();

        return year + "-" + String.format("%02d", month) + "-" + String.format("%02d", day);
    }

    public void selectDepartureDate() {
        String targetDateStr = getTargetDateStr(7);
        WebElement dayButton = driver.findElement(
                By.cssSelector("button[data-hrl-bo='" + targetDateStr + "']"));
        sleep(1000);
        dayButton.click();
    }

    public void selectReturnDate() {
        String targetDateStr = getTargetDateStr(7 + 29);
        WebElement dayButton = driver.findElement(
                By.cssSelector("button[data-hrl-bo='" + targetDateStr + "']"));
        sleep(1000);
        dayButton.click();
    }

    public void passengerDetails () {
        if (getText(TotalDaysLocator).contains("30")) {
            click(NextToPassengersDetails);
        }
        else {System.out.println("סך הימים הוא לא 30");
        }
    }

    public boolean isPassengerDetailsPage() {
        if (getText(ScreenTitle).equals("נשמח להכיר את הנוסעים שנבטח הפעם")) {
            System.out.println("הגעת לדף הנכון");
            return true;
        }
        System.out.println("הגעת לדף הלא נכון");
        return false;
    }
}



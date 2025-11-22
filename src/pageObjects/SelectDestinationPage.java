package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectDestinationPage extends BasePage{
    @FindBy (css = "#destination-3")
    private WebElement Europe;
    @FindBy (css = ".MuiButtonBase-root.MuiButton-root.jss208.MuiButton-contained.jss164.MuiButton-containedPrimary")
    private WebElement SelectTravelDatesButton;

    public SelectDestinationPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void selectEurope(){
        click(Europe);
    }

    public void clickSelectTravelDates(){
        click(SelectTravelDatesButton);
    }
}

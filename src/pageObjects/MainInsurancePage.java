package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainInsurancePage extends BasePage{
    @FindBy (css = ".MuiButtonBase-root.MuiButton-root.jss34.jss13.MuiButton-contained.jss12.MuiButton-containedPrimary")
    private WebElement ToFirstTimePurchaseButton;

    public MainInsurancePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickToFirstTimePurchaseButton(){
        click(ToFirstTimePurchaseButton);
    }
}

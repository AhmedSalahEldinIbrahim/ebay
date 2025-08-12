package pages;

import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Search extends BasePage {
    private final By searchButton = By.xpath("//*[text()='Search']");
    private final By searchBy = By.id("gh-ac");
    private final By numberOfResult = By.xpath("//*[contains(text(), ' results for ')]");
    private final By manualCheckbox = By.xpath("//*[contains(text(), 'Manual')]");


    public void searchByCarType(String carType) {
        findElement(searchBy).sendKeys(carType);
    }

    public void clickOnSearchButton() {
        findElement(searchButton).click();
    }

    public WebElement getNumberOfResult() {
        return findElement(numberOfResult);
    }

    public void clickOnManualCheckbox() {
        findElement(manualCheckbox).click();
    }
}

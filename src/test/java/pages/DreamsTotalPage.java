package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class DreamsTotalPage extends BasePage {

    // Table rows containing the statistics
    private By tableRows = By.cssSelector("table tbody tr");

    public DreamsTotalPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));
    }

    private int extractNumberFromRow(String labelText) {
        List<WebElement> rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 2) {
                String label = cells.get(0).getText().trim();
                if (label.equalsIgnoreCase(labelText)) {
                    String value = cells.get(1).getText().trim();
                    return Integer.parseInt(value);
                }
            }
        }
        throw new RuntimeException("Could not find row with label: " + labelText);
    }

    public int getGoodDreamsCount() {
        return extractNumberFromRow("Good Dreams");
    }

    public int getBadDreamsCount() {
        return extractNumberFromRow("Bad Dreams");
    }

    public int getTotalDreamsCount() {
        return extractNumberFromRow("Total Dreams");
    }

    public int getRecurringDreamsCount() {
        return extractNumberFromRow("Recurring Dreams");
    }
}


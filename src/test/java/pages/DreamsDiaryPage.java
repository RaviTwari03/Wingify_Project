package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.*;

public class DreamsDiaryPage extends BasePage {

    // adjust according to HTML
    private By tableRows = By.cssSelector("table tbody tr");

    public DreamsDiaryPage(WebDriver driver) {
        super(driver);
    }

    public void waitForPageLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));
    }

    public int getDreamCount() {
        return driver.findElements(tableRows).size();
    }

    public boolean allRowsHaveThreeColumnsFilled() {
        for (WebElement row : driver.findElements(tableRows)) {
            var cells = row.findElements(By.tagName("td"));
            if (cells.size() != 3) return false;
            for (WebElement cell : cells) {
                if (cell.getText().trim().isEmpty()) return false;
            }
        }
        return true;
    }

    public boolean dreamTypesOnlyGoodOrBad() {
        for (WebElement row : driver.findElements(tableRows)) {
            String type = row.findElements(By.tagName("td")).get(2).getText().trim();
            if (!(type.equalsIgnoreCase("Good") || type.equalsIgnoreCase("Bad"))) {
                return false;
            }
        }
        return true;
    }

    // For recurring logic
    public Map<String, Integer> getDreamFrequencyMap() {
        Map<String, Integer> freq = new HashMap<>();
        for (WebElement row : driver.findElements(tableRows)) {
            String dreamName = row.findElements(By.tagName("td")).get(0).getText().trim();
            freq.put(dreamName, freq.getOrDefault(dreamName, 0) + 1);
        }
        return freq;
    }

    public List<String> getRecurringDreamNames() {
        Map<String, Integer> freq = getDreamFrequencyMap();
        List<String> recurring = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > 1) {
                recurring.add(entry.getKey());
            }
        }
        return recurring;
    }

    // Get all dream names and types for AI validation
    public Map<String, String> getDreamNamesWithTypes() {
        Map<String, String> dreamData = new LinkedHashMap<>();
        for (WebElement row : driver.findElements(tableRows)) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            String dreamName = cells.get(0).getText().trim();
            String dreamType = cells.get(2).getText().trim();
            // Only add unique dream names (for recurring, use first occurrence)
            if (!dreamData.containsKey(dreamName)) {
                dreamData.put(dreamName, dreamType);
            }
        }
        return dreamData;
    }
}


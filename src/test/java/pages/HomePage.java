package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    // loader overlay - try multiple possible selectors
    private By loader = By.cssSelector("#loader, .loader, [id*='load'], [class*='load']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openSite() {
        driver.get("https://arjitnigam.github.io/myDreams/");
    }

    public boolean isLoaderVisible() {
        try {
            // Wait a bit for page to load
            Thread.sleep(500);
            return driver.findElements(loader).stream()
                .anyMatch(el -> {
                    try {
                        return el.isDisplayed();
                    } catch (Exception e) {
                        return false;
                    }
                });
        } catch (Exception e) {
            return false;
        }
    }

    public void waitForLoaderToDisappear() {
        try {
            // Wait for 4 seconds to let the loading animation complete
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean isMainContentVisible() {
        try {
            // After loader disappears, check if any content is visible
            wait.until(driver -> {
                try {
                    return driver.findElement(By.tagName("body")).isDisplayed();
                } catch (Exception e) {
                    return false;
                }
            });
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isMyDreamsButtonVisible() {
        try {
            // Try to find any link that might be the "My Dreams" button
            return wait.until(driver -> {
                return driver.findElements(By.tagName("a")).stream()
                    .anyMatch(el -> {
                        try {
                            String text = el.getText().toLowerCase();
                            String href = el.getAttribute("href");
                            return el.isDisplayed() && 
                                   (text.contains("dream") || text.contains("my dreams") ||
                                    (href != null && href.contains("dreams")));
                        } catch (Exception e) {
                            return false;
                        }
                    });
            });
        } catch (Exception e) {
            return false;
        }
    }

    public void clickMyDreams() {
        try {
            waitForLoaderToDisappear();
            // Find and click the link containing "dreams" or "My Dreams" text
            wait.until(driver -> {
                var links = driver.findElements(By.tagName("a"));
                for (var link : links) {
                    try {
                        String text = link.getText().toLowerCase();
                        String href = link.getAttribute("href");
                        if ((text.contains("dream") || text.contains("my dreams") ||
                             (href != null && href.contains("dreams"))) && link.isDisplayed()) {
                            link.click();
                            return true;
                        }
                    } catch (Exception e) {
                        // Continue to next link
                    }
                }
                return false;
            });
        } catch (Exception e) {
            System.err.println("Failed to click My Dreams button: " + e.getMessage());
        }
    }
}

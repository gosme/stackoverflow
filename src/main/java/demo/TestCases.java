package demo;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.InvalidSelectorException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.stream.Collectors;

import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        //WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    // Write Test Cases Here

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://stackoverflow.com/");
        if (driver.getCurrentUrl().contains("stackoverflow")) {
            System.out.println("URL is correct");
        } else {
            System.out.println("URL is incorrect");
        }
        System.out.println("end Test case: testCase01");
    }

    public void testCase02() throws InterruptedException, InvalidSelectorException{
        System.out.println("Start Test case: testCase02");
        WebElement searchBar = driver.findElement(By.xpath(".//input[@role='combobox']"));
        searchBar.sendKeys("Python list comprehension"+Keys.ENTER);
        System.out.println("Search for \"Python list comprehension\" is performed");
        Thread.sleep(3000); // Wait for 3 seconds to allow search results to load
        System.out.println("Checking for human verification...");
        if (!driver.getCurrentUrl().contains("search?q=")) {
            if (driver.findElements(By.xpath(".//h1[contains(text(), 'Human verification')]")) .size() > 0) {
                System.out.println("Human verification detected");
                Thread.sleep(15000); // Wait for 10 seconds to allow manual verification
                System.out.println("Resuming test after manual verification...");
            } else {
                System.out.println("No human verification detected");
            }
        }
        List<WebElement> results = driver.findElements(By.xpath("//span[contains(@title, 'Question') or contains(@title, 'Answer')]/ancestor::h3/following-sibling::div[ancestor::div[contains(@class, 'summaries')]]")).stream().limit(5).collect(Collectors.toList());
        System.out.println("Checking if relevant questions and answers related to \"Python list comprehension\" are displayed...");
        if (results.size() > 0) {
            Boolean relevantResults = false;
            for (WebElement result : results) {
                String resultText = result.getText().toLowerCase();
                if (resultText.contains("python") || resultText.contains("list") || resultText.contains("comprehension")) {
                    relevantResults = true;
                    break;
                }
            }
            if (relevantResults) {
                    System.out.println("Relevant questions and answers related to \"Python list comprehension\" are displayed.");
                } else {
                    System.out.println("Irrelevant questions and answers are displayed.");
                }
        } else {
            System.out.println("Testcase failed");
        }
        System.out.println("end Test case: testCase02");
    }

    public void testCase03() {
        System.out.println("Start Test case: testCase03");
        WebElement tagSection = driver.findElement(By.xpath(".//div[contains(concat(' ', normalize-space(@class), ' '), ' js-pinned-left-sidebar ')]//ol//li/a[contains(@href, '/tags')]"));
        tagSection.click();
        WebElement tagFilter = driver.findElement(By.xpath(".//input[@id='tagfilter']"));
        tagFilter.sendKeys("javascript"+Keys.ENTER);
        List<WebElement> tagResults = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[contains(concat(' ', normalize-space(@class), ' '), 'grid--item')]//a")));
        if (tagResults.size() > 0) {
            for (WebElement result : tagResults) {
                if (result.getText().toLowerCase().contains("javascript")) {
                    result.click();
                    break;
                } else {
                    System.out.println("Irrelevant results are displayed.");
                }
            }
        } else {
            System.out.println("Testcase failed");
        }
        List<WebElement> results = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[contains(concat(' ', normalize-space(@id), ' '), 'question-summary')]")));
        if (driver.getCurrentUrl().contains("javascript") && results.size() > 0) {
            Boolean relevantResults = false;
            for (WebElement result : results) {
                if (result.getText().toLowerCase().contains("javascript")) {
                    relevantResults = true;
                } else {
                    relevantResults = false;
                    break;
                }
            }
            if (relevantResults) {
                System.out.println("Relevant questions and answers related to \"javascript\" are displayed.");
            } else {
                System.out.println("Irrelevant questions and answers are displayed.");
            }
        } else {
            System.out.println("Testcase failed");
        }
        
        System.out.println("end Test case: testCase03");
    }

    public void testCase04() {
        System.out.println("Start Test case: testCase04");
        driver.get("https://stackoverflow.com/questions");
        driver.findElement(By.xpath(".//button[contains(@class, 's-btn') and contains(@class, 's-btn__muted') and contains(@class, 's-btn__dropdown')]")).click();
        System.out.println("Clicked on the sort dropdown");
        WebElement scoreSortButton = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(concat(' ', normalize-space(@href), ' '), 'tab=Votes')]")));
        scoreSortButton.click();
        System.out.println("Clicked on the sort by votes option");
        List<WebElement> results = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='questions']/div[1]/div/div[1]/div[1]/div[1]//span[contains(@class,'stats-item-number')]")));
        System.out.println("Checking if questions are sorted by votes in descending order...");
        if (results.size() > 0) {
            Boolean sortedResults = true;
            int previousVotes = Integer.MAX_VALUE;
            for (WebElement result : results) {
                int currentVotes = Integer.parseInt(result.getText().replaceAll("[^0-9]", ""));
                if (currentVotes > previousVotes) {
                    sortedResults = false;
                    break;
                }
                previousVotes = currentVotes;
            }
            if (sortedResults) {
                System.out.println("Questions are sorted by votes in descending order.");
            } else {
                System.out.println("Questions are not sorted by votes in descending order.");
            }
        } else {
            System.out.println("Testcase failed");
        }
        System.out.println("end Test case: testCase04");
    }
}

package testing.project.bot;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class Bot {
    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actionProvider;

    private final String url;
    private final long timeout; //TODO split or adapt to millis

    public Bot(String url, long timeout) {
        this.url = url;
        this.timeout = timeout;
    }

    public void initialize(){
        initializeDriver();
        initializeWait();
        initializeActionProvider();
    }

    public void pause(long timeout) {
        actionProvider.pause(timeout).build().perform();
    }

    protected void pause() {
        pause(timeout);
    }

    private void clickBy(By by) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(by));
        actionProvider.moveToElement(element).perform();
        element.click();
    }

    public void clickByXpath(String xPath) {
        clickBy(By.xpath(xPath));
    }

    public void clickById(String id) {
        clickBy(By.id(id));
    }

    private void writeTextBy(By by, String text) {
        clickBy(by);
        WebElement selector = wait.until(driver -> driver.findElement(by));
        for (char ch : text.toCharArray()) {
            selector.sendKeys(String.valueOf(ch));
            pause();
        }
    }

    public void writeTextByXpath(String xPath, String text) {
        writeTextBy(By.xpath(xPath), text);
    }

    protected void writeTextById(String id, String text) {
        writeTextBy(By.id(id), text);
    }

    private void selectOverDropdownBy(By by, int optionIndex) {
        WebElement dropdown = wait.until(ExpectedConditions.presenceOfElementLocated(by));
        dropdown.click();
        pause(Duration.ofSeconds(1).toMillis());

        Select select = new Select(dropdown);
        select.selectByIndex(optionIndex);
        pause(Duration.ofSeconds(2).toMillis());
    }

    protected void selectOverDropdownById(String id, int optionIndex) {
        selectOverDropdownBy(By.id(id), optionIndex);
    }

    protected void selectOverDropdownByXpath(String xPath, int optionIndex) {
        selectOverDropdownBy(By.xpath(xPath), optionIndex);
    }

    private void scrollToElementBy(By by) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(by));
        actionProvider.moveToElement(element).perform();
    }

    protected void scrollToElementByXPath(String xPath) {
        scrollToElementBy(By.xpath(xPath));
    }

    public void goBack() {
        driver.navigate().back();
    }

    protected void scrollToTop() {
        actionProvider.sendKeys(Keys.HOME).perform();
    }

    public void scrollToBottom() {
        actionProvider.sendKeys(Keys.END).perform();
    }

    public void overKeyboardPickAvailableOptionByXpath(String xpath, int option) {
        clickByXpath(xpath);
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        for (int i = 0; i < option; i++) {
            input.sendKeys(Keys.ARROW_DOWN);
            pause();
        }
        input.sendKeys(Keys.ENTER);
    }

    private void initializeActionProvider() {
        actionProvider = new Actions(driver);
    }

    private void initializeWait() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    private void initializeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
    }

    public void connect() {
        driver.get(url);
    }

    public void quit() {
        pause();
        driver.quit();
    }
}

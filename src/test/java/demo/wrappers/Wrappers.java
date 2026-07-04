package demo.wrappers;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void enterText(WebElement element, String text) {
        try {
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void radioButton(ChromeDriver driver, String radioButtonText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(@class,'OvPDhc') and contains(text(),'"+ radioButtonText + "')]/../../..//div[@class='vd3tt']")));
        WebElement element = driver.findElement(By.xpath("//span[contains(@class,'OvPDhc') and contains(text(),'"+ radioButtonText + "')]/../../..//div[@class='vd3tt']"));
        element.click();
    }

    public static void checkBox(ChromeDriver driver, String checkboxText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(@class,'n5vBHf') and contains(text(),'"+ checkboxText + "')]/../../preceding-sibling::div[contains(@id,'i')]")));
        WebElement element = driver.findElement(By.xpath("//span[contains(@class,'n5vBHf') and contains(text(),'"+ checkboxText + "')]/../../preceding-sibling::div[contains(@id,'i')]"));
        element.click();
    }

    public static void dropDownClick(ChromeDriver driver, String dropDownText) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'QXL7Te')]//span[text()='"+dropDownText+"']")));
            WebElement element = driver.findElement(By.xpath("//div[contains(@class,'QXL7Te')]//span[text()='"+dropDownText+"']"));
            element.click();
    }

    public static void clickOnElement(ChromeDriver driver, WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public static String getdateSevenDaysAgo() {
        LocalDate currentDate = LocalDate.now();
        // Subtract 7 days
        LocalDate dateMinus7Days = currentDate.minusDays(7);
        // Define the desired format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // Format the current date
        String formattedDate = dateMinus7Days.format(formatter);

        return formattedDate;
    }

    public static String getEpochTimeAsString(){
         // create epoch time string
         long epochTime = System.currentTimeMillis()/1000;
         String epochTimeString = String.valueOf(epochTime);
         return epochTimeString;
    }

}
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterDetails() {

        driver.findElement(By.id("inputName")).sendKeys("Lalitha");
        driver.findElement(By.id("address")).sendKeys("Bhagya Lakshmi peta, rd no. 6");
        driver.findElement(By.id("city")).sendKeys("Tadepalligudem");
        driver.findElement(By.id("state")).sendKeys("Andhra Pradesh");
        driver.findElement(By.id("zipCode")).sendKeys("534102");

        new Select(driver.findElement(By.id("cardType"))).selectByVisibleText("Visa");

        driver.findElement(By.id("creditCardNumber")).sendKeys("5527103263457789");
        driver.findElement(By.id("creditCardMonth")).clear();
        driver.findElement(By.id("creditCardMonth")).sendKeys("09");
        driver.findElement(By.id("creditCardYear")).clear();
        driver.findElement(By.id("creditCardYear")).sendKeys("2026");
        driver.findElement(By.id("nameOnCard")).sendKeys("Lalitha");
    }

    public void purchaseFlight() {
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }
}

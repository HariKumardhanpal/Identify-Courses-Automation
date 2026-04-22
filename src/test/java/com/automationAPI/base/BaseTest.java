package com.automationAPI.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class BaseTest {
    // Mechanics: This creates a unique 'silo' for each thread.
    // Thread 1's driver will never be visible to Thread 2.
    private static ThreadLocal<WebDriver> driverContainer = new ThreadLocal<>();

    @BeforeMethod
    public void setUp() {
        // We use Edge as per your existing Hooks configuration
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--headless"); // No GUI
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        WebDriver driver = new EdgeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Push the instance into the ThreadLocal silo
        driverContainer.set(driver);
    }

    // This method is the "Bridge" your tests will use to get the correct driver
    public WebDriver getDriver() {
        return driverContainer.get();
    }

    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
        }
        // Memory Cleanup: Crucial to prevent 'Zombie' threads
        driverContainer.remove();
    }
}
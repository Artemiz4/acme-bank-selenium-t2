package com.acmebank;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AcmeBankLoginTest {
    private static WebDriver driver;

    @BeforeAll
    static void configurarWebDriver() {
        
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);

        
        driver.manage().window().maximize();

        driver.manage().deleteAllCookies();

        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String url = Paths.get("src/test/resources/login_acmebank.html").toUri().toString();
        driver.get(url);
    }

    @Test
    void testConfiguracionYCargaPagina() {
        assertEquals("ACME Bank - Login", driver.getTitle());
    }
}
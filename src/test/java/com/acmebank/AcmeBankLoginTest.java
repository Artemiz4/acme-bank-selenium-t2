package com.acmebank;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
     @AfterAll
    static void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
    @Test
    void testEscenario1LoginExitoso() {
        WebElement usuarioInput = driver.findElement(By.id("username"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.id("loginBtn"));

        usuarioInput.clear();
        usuarioInput.sendKeys("admin");

        passwordInput.clear();
        passwordInput.sendKeys("12345");

        loginBtn.click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Bienvenido, admin", mensaje.getText());
    }
     @Test
    void testEscenario2CredencialesInvalidas() {
        WebElement usuarioInput = driver.findElement(By.id("username"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.id("loginBtn"));

        usuarioInput.clear();
        usuarioInput.sendKeys("usuario_malo");

        passwordInput.clear();
        passwordInput.sendKeys("99999");

        loginBtn.click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Credenciales inválidas", mensaje.getText());
    }
     @Test
    void testEscenario3CamposVacios() {
        WebElement usuarioInput = driver.findElement(By.id("username"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.id("loginBtn"));

        usuarioInput.clear();
        passwordInput.clear();

        loginBtn.click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Todos los campos son obligatorios", mensaje.getText());
    }
    @Test
    void testBloqueCCerrarSesion() {
        WebDriver driverSesion = new ChromeDriver(new ChromeOptions());
        driverSesion.manage().window().maximize();
        String url = Paths.get("src/test/resources/login_acmebank.html").toUri().toString();
        driverSesion.get(url);

        driverSesion.quit();
    }
}
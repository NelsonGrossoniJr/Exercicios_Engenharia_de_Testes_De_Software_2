package org.example.exercicio_4;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

public class PreencherLoginTest extends BaseTest {
    private void preencherLoginComEmailESenhaCorretos() throws InterruptedException {
        driver.get("https://demowebshop.tricentis.com/login");

        driver.findElement(By.cssSelector(".ico-login")).click();

        driver.findElement(By.id("Email")).sendKeys("JohnCCW@email.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        Thread.sleep(600);

        driver.findElement(By.cssSelector(".button-1.login-button")).click();
    }

    private void preencherLoginComEmailESenhaIncorretos() throws InterruptedException {
        driver.get("https://demowebshop.tricentis.com/login");

        driver.findElement(By.cssSelector(".ico-login")).click();

        driver.findElement(By.id("Email")).sendKeys("to@incorreto@.com");
        driver.findElement(By.id("Password")).sendKeys("1234");
        Thread.sleep(600);

        driver.findElement(By.cssSelector(".button-1.login-button")).click();
    }

    private void realizandoLogout() {
        driver.findElement(By.linkText("Log out")).click();
    }

    @Test
    @DisplayName("Deve testar: https://demowebshop.tricentis.com/login ")
    void testaVariacaoDePreencherLogin() throws InterruptedException {
        preencherLoginComEmailESenhaIncorretos();
        preencherLoginComEmailESenhaCorretos();
        realizandoLogout();

    }
}

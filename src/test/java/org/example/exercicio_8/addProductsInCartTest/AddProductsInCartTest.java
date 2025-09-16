package org.example.exercicio_8.addProductsInCartTest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AddProductsInCartTest extends BaseTest {

    private void scrollParaBaixoEm300px() {
        JavascriptExecutor executorJavascript = (JavascriptExecutor) driver;
        executorJavascript.executeScript("window.scrollBy(0, 300);");
    }

    private void scrollParaCimaEm300px() {
        JavascriptExecutor executorJavascript = (JavascriptExecutor) driver;
        executorJavascript.executeScript("window.scrollBy(0, -300);");
    }

    private void preencherLogin() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();
    }

    private void adicionarProdutosNoCarrinho() throws InterruptedException {
        List<WebElement> botoesAdicionarAoCarrinho = driver.findElements(By.cssSelector(".btn.btn_primary.btn_small.btn_inventory"));

        for (WebElement botao : botoesAdicionarAoCarrinho) {
            botao.click();

            Thread.sleep(200);
        }
    }

    private void visualizarCarrinho() {
        driver.findElement(By.cssSelector(".shopping_cart_link")).click();
    }

    @Test
    @DisplayName("Deve testar: https://www.saucedemo.com/ ")
    void testaAdicionarProdutosNoCarrinho() throws InterruptedException {
        preencherLogin();
        Thread.sleep(600);
        scrollParaBaixoEm300px();
        Thread.sleep(600);
        adicionarProdutosNoCarrinho();
        Thread.sleep(2000);
        scrollParaCimaEm300px();
        Thread.sleep(2000);
        visualizarCarrinho();
        Thread.sleep(2000);
        scrollParaBaixoEm300px();
        Thread.sleep(2000);
        scrollParaBaixoEm300px();
        Thread.sleep(2000);
        scrollParaBaixoEm300px();

    }
}

package org.example.exercicio_3.addReviewOnProductTest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class AddReviewOnProductTest extends BaseTest{

    private void scrollParaBaixoEm300px() {
        JavascriptExecutor executorJavascript = (JavascriptExecutor) driver;
        executorJavascript.executeScript("window.scrollBy(0, 300);");
    }

    private void preencherLogin() throws InterruptedException {

        driver.findElement(By.cssSelector(".ico-login")).click();

        driver.findElement(By.id("Email")).sendKeys("JohnCCW@email.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        Thread.sleep(600);

        driver.findElement(By.cssSelector(".button-1.login-button")).click();
    }

    private void escolherProdutoEAbrirAvaliacao() throws InterruptedException {
        driver.findElement(By.cssSelector(".button-2.product-box-add-to-cart-button")).click();
        Thread.sleep(600);
        driver.findElement(By.linkText("Add your review")).click();
    }

    private void preencherAvaliacaoDoProduto() {
        driver.findElement(By.id("AddProductReview_Title")).sendKeys("Produto Avaliado");
        driver.findElement(By.id("AddProductReview_ReviewText")).sendKeys("Muito Top, testado e aprovado mas de acordo com a propaganda, esperava mais. :(");
        driver.findElement(By.id("addproductrating_4")).click();
        driver.findElement(By.cssSelector(".button-1.write-product-review-button")).click();
    }

    @Test
    @DisplayName("Deve testar: https://demowebshop.tricentis.com/")
    void testaAdicionarAvaliacaoDoProduto() throws InterruptedException {
        preencherLogin();
        scrollParaBaixoEm300px();
        escolherProdutoEAbrirAvaliacao();
        preencherAvaliacaoDoProduto();
    }
}

package org.example.exercicio_3.registerUserTest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegisterUserTest extends BaseTest {

    private void scrollParaBaixoEm350px() {
        JavascriptExecutor executorJavascript = (JavascriptExecutor) driver;
        executorJavascript.executeScript("window.scrollBy(0, 350);");
    }

    private void preencherInformacoesPessoais() {
        driver.findElement(By.id("firstName")).sendKeys("Leonardo");
        driver.findElement(By.id("lastName")).sendKeys("Gloria");
        driver.findElement(By.id("userEmail")).sendKeys("teste@teste.com");
        driver.findElement(By
                        .xpath("//label[contains(@for,'gender-radio')][normalize-space()='Male']"))
                .click();
        driver.findElement(By.id("userNumber")).sendKeys("99989795963");
    }

    private void preencherDataDeNascimento() {
        WebElement dataDeNascimento = driver.findElement(By.id("dateOfBirthInput"));
        JavascriptExecutor executorJavascript = (JavascriptExecutor) driver;
        executorJavascript.executeScript("window.scrollBy(0, 300);");
        dataDeNascimento.click();
        dataDeNascimento.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        dataDeNascimento.sendKeys("12 Dec 1988");
        dataDeNascimento.sendKeys(Keys.ENTER);
    }

    private void adicionarAssuntos() {
        WebElement campoAssuntos = driver.findElement(By.id("subjectsInput"));
        campoAssuntos.sendKeys("Maths");
        campoAssuntos.sendKeys(Keys.ENTER);
        campoAssuntos.sendKeys("Chemis");
        campoAssuntos.sendKeys(Keys.ENTER);
    }

    private void selecionarHobbies() {
        driver.findElement(By
                .xpath("//label[normalize-space()='Sports']")).click();

        driver.findElement(By
                .xpath("//label[normalize-space()='Music']")).click();
    }

    private void enviarFoto() {
        Path caminho = Paths.get("C://Users//nelso//IdeaProjects//TP3_EngenhariaDeTestesDeSoftware_//src//test//java//org//example//exercicio_3//registerUserTest//arq_teste.txt");
        driver.findElement(By.id("uploadPicture")).sendKeys(caminho.toString());
    }

    private void preencherEnderecoAtual() {
        WebElement elemento = driver.findElement(By.id("currentAddress"));
        new Actions(driver)
                .scrollToElement(elemento)
                .sendKeys("Rua Teeste, 42 Terra")
                .perform();
    }

    private void selecionarEstadoECidade() throws InterruptedException {
        WebElement campoEstado = driver.findElement(By.id("react-select-3-input"));
        campoEstado.sendKeys("NCR");
        campoEstado.sendKeys(Keys.ENTER);
        Thread.sleep(1600);

        WebElement campoCidade = driver.findElement(By.id("react-select-4-input"));
        campoCidade.sendKeys("Delhi");
        campoCidade.sendKeys(Keys.ENTER);
    }

    private void enviarFormulario() {
        WebElement botaoEnviar = driver.findElement(By.id("submit"));
        botaoEnviar.click();
    }

    private void verificarSucessoDoEnvio() {
        WebElement confirmacaoDeRegistro = driver.findElement(By.id("example-modal-sizes-title-lg"));
        String textoAtual = confirmacaoDeRegistro.getText();
        String textoEsperado = "Thanks for submitting the form";
        assertEquals(textoEsperado, textoAtual);
    }

    @Test
    @DisplayName("Deve testar: https://demoqa.com/automation-practice-form ")
    void testaFormularioDeRegistroDoUsuario() throws InterruptedException {
        scrollParaBaixoEm350px();
        preencherInformacoesPessoais();
        preencherDataDeNascimento();
        adicionarAssuntos();
        selecionarHobbies();
        enviarFoto();
        Thread.sleep(1600);
        preencherEnderecoAtual();
        selecionarEstadoECidade();
        enviarFormulario();
        verificarSucessoDoEnvio();
    }
}

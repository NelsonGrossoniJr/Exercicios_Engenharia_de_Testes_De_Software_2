package org.example.exercicio_5;

import org.example.exercicio_3.contactUsTest.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContactUsTest extends BaseTest {

    private void scrollParaBaixoEm350px() {
        JavascriptExecutor executorJavascript = (JavascriptExecutor) driver;
        executorJavascript.executeScript("window.scrollBy(0, 350);");
    }

    private void preencherNomeCompletoETestar() {
        String nomeEsperado = "John Constantine Cena Wick";

        WebElement inputNome = driver.findElement(By.id("userName"));

        inputNome.sendKeys(nomeEsperado);
        String nomeAtual = inputNome.getAttribute("value");

        assertEquals(nomeEsperado, nomeAtual,"Nome esperado deve ser igual a nome atual");
    }

    private void preencherEmailETestar() {
        String emailEsperado = "JohnCCW@email.com";

        WebElement inputEmail = driver.findElement(By.id("userEmail"));

        inputEmail.sendKeys(emailEsperado);
        String emailAtual = inputEmail.getAttribute("value");

        assertEquals(emailEsperado, emailAtual,"Email esperado deve ser igual a email atual");
    }

    private void preencherEnderecoETestar() {
        String enderecoEsperado = "Chinatown, 415, rua B";

        WebElement inputEndereco = driver.findElement(By.id("currentAddress"));

        inputEndereco.sendKeys(enderecoEsperado);
        String enderecoAtual = inputEndereco.getAttribute("value");

        assertEquals(enderecoEsperado, enderecoAtual,"Endereco esperado deve ser igual a email atual");
    }

    private void preencherEnderecoPermanenteETestar() {
        String enderecoPermanenteEsperado = "Vale dos sonhos";

        WebElement inputEnderecoPermanente = driver.findElement(By.id("permanentAddress"));

        inputEnderecoPermanente.sendKeys(enderecoPermanenteEsperado);
        String enderecoPermanenteAtual = inputEnderecoPermanente.getAttribute("value");

        assertEquals(enderecoPermanenteEsperado, enderecoPermanenteAtual,"Endereco esperado deve ser igual a email atual");
    }

    private void enviarFormulario() {
        WebElement botaoEnviar = driver.findElement(By.id("submit"));
        botaoEnviar.click();
    }

    @Test
    @DisplayName("Deve testar: https://demoqa.com/text-box ")
    void testaFormularioParaEnviarInformacoesDeContato() {
        preencherNomeCompletoETestar();
        scrollParaBaixoEm350px();
        preencherEmailETestar();
        preencherEnderecoETestar();
        preencherEnderecoPermanenteETestar();
        scrollParaBaixoEm350px();
        enviarFormulario();
    }
}

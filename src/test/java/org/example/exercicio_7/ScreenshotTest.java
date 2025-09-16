package org.example.exercicio_7;


import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenshotTest extends BaseTest {
    @Test
    void deveSalvarScreenDaPaginaEDoElemento() throws IOException {
        driver.get("https://www.wikipedia.org/");
        File full = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.move(full.toPath(), Path.of("C:\\Users\\nelso\\IdeaProjects\\TP3_EngenhariaDeTestesDeSoftware_\\src\\test\\java\\org\\example\\exercicio_7\\screenshots", "wikipedia-home.png"));

        WebElement element = driver.findElement(By.id("searchInput"));
        File input = element.getScreenshotAs(OutputType.FILE);
        Files.move(input.toPath(), Path.of("C:\\Users\\nelso\\IdeaProjects\\TP3_EngenhariaDeTestesDeSoftware_\\src\\test\\java\\org\\example\\exercicio_7\\screenshots", "wikipedia-searchInput.png"));
    }

}

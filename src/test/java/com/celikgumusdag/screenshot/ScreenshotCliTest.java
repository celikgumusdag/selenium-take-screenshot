package com.celikgumusdag.screenshot;

import static org.mockito.Mockito.*;
import static org.testng.Assert.*;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScreenshotCliTest {
    @Test
    public void parsesDefaultAndCustomArguments() {
        ScreenshotRequest defaults = ScreenshotCli.parse(new String[0]);
        assertEquals(defaults.url().toString(), "https://www.google.com/");
        assertEquals(defaults.output(), Path.of("screenshots/screenshot.png").toAbsolutePath().normalize());

        ScreenshotRequest custom = ScreenshotCli.parse(new String[]{"http://example.com", "out/page.png"});
        assertEquals(custom.url().toString(), "http://example.com");
        assertEquals(custom.output(), Path.of("out/page.png").toAbsolutePath().normalize());
    }

    @Test
    public void rejectsInvalidArguments() {
        for (String url : new String[]{"file:///tmp/test", "https:/missing-host", "relative"}) {
            expectThrows(IllegalArgumentException.class, () -> ScreenshotCli.parse(new String[]{url}));
        }
        expectThrows(IllegalArgumentException.class,
                () -> ScreenshotCli.parse(new String[]{"one", "two", "three"}));
        expectThrows(IllegalArgumentException.class,
                () -> ScreenshotCli.parse(new String[]{"https://exa mple.com"}));
    }

    @Test
    public void requestRejectsNullValues() {
        expectThrows(NullPointerException.class,
                () -> new ScreenshotRequest(null, Path.of("image.png")));
        expectThrows(NullPointerException.class,
                () -> new ScreenshotRequest(URI.create("https://example.com"), null));
    }

    @Test
    public void capturesScreenshotAndAlwaysClosesBrowser() throws Exception {
        Path directory = Files.createTempDirectory("screenshot-test");
        Path output = directory.resolve("nested/page.png");
        byte[] image = {1, 2, 3};
        try (var drivers = mockConstruction(ChromeDriver.class, (driver, context) ->
                when(driver.getScreenshotAs(OutputType.BYTES)).thenReturn(image))) {
            ScreenshotCli.main(new String[]{"https://example.com", output.toString()});
            ChromeDriver driver = drivers.constructed().getFirst();
            verify(driver).get("https://example.com");
            verify(driver).quit();
            assertEquals(Files.readAllBytes(output), image);
        } finally {
            Files.deleteIfExists(output);
            Files.deleteIfExists(output.getParent());
            Files.deleteIfExists(directory);
        }
    }

    @Test
    public void closesBrowserWhenNavigationFails() {
        try (var drivers = mockConstruction(ChromeDriver.class, (driver, context) ->
                doThrow(new IllegalStateException("navigation failed")).when(driver).get(anyString()))) {
            expectThrows(IllegalStateException.class,
                    () -> ScreenshotCli.main(new String[]{"https://example.com"}));
            verify(drivers.constructed().getFirst()).quit();
        }
    }

    @Test
    public void closesBrowserWhenScreenshotFails() {
        try (var drivers = mockConstruction(ChromeDriver.class, (driver, context) ->
                when(driver.getScreenshotAs(OutputType.BYTES))
                        .thenThrow(new IllegalStateException("capture failed")))) {
            expectThrows(IllegalStateException.class,
                    () -> ScreenshotCli.main(new String[]{"https://example.com"}));
            verify(drivers.constructed().getFirst()).quit();
        }
    }

    @Test
    public void closesBrowserWhenOutputCannotBeWritten() throws Exception {
        Path directory = Files.createTempDirectory("screenshot-output");
        try {
            try (var drivers = mockConstruction(ChromeDriver.class, (driver, context) ->
                    when(driver.getScreenshotAs(OutputType.BYTES)).thenReturn(new byte[]{1}))) {
                expectThrows(IOException.class, () -> ScreenshotCli.main(
                        new String[]{"https://example.com", directory.toString()}));
                verify(drivers.constructed().getFirst()).quit();
            }
        } finally {
            Files.deleteIfExists(directory);
        }
    }

    @Test
    public void rejectsNullDriverFactory() {
        expectThrows(NullPointerException.class, () -> new ScreenshotService(null));
    }

    @Test
    public void serviceUsesInjectedDriver() throws Exception {
        Path output = Files.createTempFile("screenshot-service", ".png");
        WebDriver driver = mock(WebDriver.class, withSettings().extraInterfaces(
                org.openqa.selenium.TakesScreenshot.class));
        byte[] bytes = {9, 8, 7};
        when(((org.openqa.selenium.TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES))
                .thenReturn(bytes);
        try {
            new ScreenshotService(() -> driver).capture(new ScreenshotRequest(
                    URI.create("https://example.com"), output));
            verify(driver).get("https://example.com");
            verify(driver).quit();
            assertEquals(Files.readAllBytes(output), bytes);
        } finally {
            Files.deleteIfExists(output);
        }
    }
}

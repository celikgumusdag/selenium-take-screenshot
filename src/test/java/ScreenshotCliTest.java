package com.celikgumusdag.screenshot;

import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import static org.mockito.Mockito.*;
import static org.testng.Assert.*;

public class ScreenshotCliTest {
    @Test
    public void parsesDefaultsAndCustomArguments() {
        var defaults = ScreenshotCli.parse(new String[]{});
        assertEquals(defaults.url().toString(), "https://www.google.com/");
        assertEquals(defaults.output(), Path.of("tmp/screenshot.png").toAbsolutePath());
        var custom = ScreenshotCli.parse(new String[]{"http://example.com", "out/page.png"});
        assertEquals(custom.url().toString(), "http://example.com");
        assertEquals(custom.output(), Path.of("out/page.png").toAbsolutePath());
    }

    @Test
    public void rejectsInvalidArguments() {
        for (String url : new String[]{"file:///tmp/test", "https:/missing-host", "relative"}) {
            expectThrows(IllegalArgumentException.class, () -> ScreenshotCli.parse(new String[]{url}));
        }
        expectThrows(IllegalArgumentException.class, () -> ScreenshotCli.parse(new String[]{"a", "b", "c"}));
    }

    @Test
    public void capturesAndClosesBrowser() throws Exception {
        Path dir = Files.createTempDirectory("screenshot-test");
        Path output = dir.resolve("nested/page.png");
        byte[] image = {1, 2, 3};
        try (var drivers = mockConstruction(ChromeDriver.class, (driver, context) ->
                when(driver.getScreenshotAs(OutputType.BYTES)).thenReturn(image))) {
            ScreenshotCli.main(new String[]{"https://example.com", output.toString()});
            var driver = drivers.constructed().getFirst();
            verify(driver).get("https://example.com");
            verify(driver).quit();
            assertEquals(Files.readAllBytes(output), image);
        } finally {
            Files.deleteIfExists(output);
            Files.deleteIfExists(output.getParent());
            Files.deleteIfExists(dir);
        }
    }

    @Test
    public void closesBrowserOnFailure() {
        try (var drivers = mockConstruction(ChromeDriver.class, (driver, context) ->
                doThrow(new IllegalStateException("navigation failed")).when(driver).get(anyString()))) {
            expectThrows(IllegalStateException.class, () ->
                    ScreenshotCli.main(new String[]{"https://example.com"}));
            verify(drivers.constructed().getFirst()).quit();
        }
    }
}

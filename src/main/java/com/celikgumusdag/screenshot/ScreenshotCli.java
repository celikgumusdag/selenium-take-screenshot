package com.celikgumusdag.screenshot;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class ScreenshotCli {
    private ScreenshotCli() {}

    public static void main(String[] args) throws IOException {
        var request = parse(args);
        capture(request);
        System.out.println("Screenshot saved to " + request.output());
    }

    static Request parse(String[] args) {
        if (args.length > 2) {
            throw new IllegalArgumentException("Usage: [url] [output.png]");
        }
        URI url = URI.create(args.length > 0 ? args[0] : "https://www.google.com/");
        if (!("https".equalsIgnoreCase(url.getScheme()) || "http".equalsIgnoreCase(url.getScheme()))
                || url.getHost() == null) {
            throw new IllegalArgumentException("Expected an absolute HTTP(S) URL");
        }
        Path output = Path.of(args.length > 1 ? args[1] : "tmp/screenshot.png").toAbsolutePath();
        return new Request(url, output);
    }

    static void capture(Request request) throws IOException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--window-size=1920,1080");
        WebDriver driver = new ChromeDriver(options);
        try {
            driver.get(request.url().toString());
            byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.createDirectories(request.output().getParent());
            Files.write(request.output(), image);
        } finally {
            driver.quit();
        }
    }

    record Request(URI url, Path output) {}
}

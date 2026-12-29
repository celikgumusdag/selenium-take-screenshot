package com.celikgumusdag.screenshot;

import java.net.URI;
import java.nio.file.Path;

public final class ScreenshotCli {
    private static final String DEFAULT_URL = "https://www.google.com/";
    private static final Path DEFAULT_OUTPUT = Path.of("screenshots", "screenshot.png");

    private ScreenshotCli() {
    }

    public static void main(String[] args) throws Exception {
        ScreenshotRequest request = parse(args);
        ScreenshotService.chrome().capture(request);
        System.out.println("Screenshot saved to " + request.output());
    }

    static ScreenshotRequest parse(String[] args) {
        if (args.length > 2) {
            throw new IllegalArgumentException("Usage: [url] [output.png]");
        }

        URI url = URI.create(args.length == 0 ? DEFAULT_URL : args[0]);
        String scheme = url.getScheme();
        boolean supportedScheme = "http".equalsIgnoreCase(scheme)
                || "https".equalsIgnoreCase(scheme);

        if (!supportedScheme || url.getHost() == null) {
            throw new IllegalArgumentException("Expected an absolute HTTP(S) URL");
        }

        Path output = Path.of(args.length < 2 ? DEFAULT_OUTPUT.toString() : args[1])
                .toAbsolutePath()
                .normalize();

        return new ScreenshotRequest(url, output);
    }
}

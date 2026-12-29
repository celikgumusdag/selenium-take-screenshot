package com.celikgumusdag.screenshot;

import java.net.URI;
import java.nio.file.Path;
import java.util.Objects;

record ScreenshotRequest(URI url, Path output) {
    ScreenshotRequest {
        Objects.requireNonNull(url, "url");
        Objects.requireNonNull(output, "output");
    }
}

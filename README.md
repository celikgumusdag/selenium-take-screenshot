<p align="center">
  <img src="icons/favicon.svg" alt="Screenshot camera logo" width="112">
</p>

<h1 align="center">Selenium Take Screenshot</h1>

<p align="center">
  <a href="VERSIONS.md"><img src="docs/badges/version.svg" alt="Version"></a>
  <a href="VERSIONS.md"><img src="docs/badges/version-notes.svg" alt="Version notes"></a>
</p>

<p align="center">
  Capture a web page from the command line with Java and Selenium.<br>
  Run Chrome headless and save the viewport as a PNG.
</p>

<p align="center">
  <a href="https://github.com/celikgumusdag/selenium-take-screenshot/actions/workflows/test.yml"><img src="https://github.com/celikgumusdag/selenium-take-screenshot/actions/workflows/test.yml/badge.svg" alt="Test and capture status"></a>
</p>

<p align="center">
  <a href="https://www.java.com"><img src="docs/badges/java.svg" alt="Java version"></a>
  <a href="https://www.selenium.dev"><img src="docs/badges/selenium.svg" alt="Selenium version"></a>
  <a href="https://maven.apache.org"><img src="docs/badges/maven.svg" alt="Maven version"></a>
</p>

## Screenshots

The [Test and capture workflow](https://github.com/celikgumusdag/selenium-take-screenshot/actions/workflows/test.yml) produces an `example.com` viewport PNG as a downloadable **screenshot** artifact on a successful run. No captured image is checked into this repository yet.

## What it does

- Opens an HTTP or HTTPS URL in headless Chrome.
- Saves a 1920 × 1080 viewport screenshot as a PNG.
- Creates the output directory and closes Chrome after capture, including on failure.
- Uses Selenium Manager to resolve the Chrome driver.

## Local development

Install Java 17+, Maven 3.8+ and Chrome. The first run may need internet access to resolve dependencies and the driver.

```bash
git clone https://github.com/celikgumusdag/selenium-take-screenshot.git
cd selenium-take-screenshot
mvn clean test
mvn exec:java
```

The default output is `tmp/screenshot.png` for `https://www.google.com/`.

### Capture another page

```bash
mvn exec:java -Dexec.args="https://example.com screenshots/example.png"
```

| Argument | Default |
| :--- | :--- |
| URL | `https://www.google.com/` |
| Output | `tmp/screenshot.png` |

Existing files are overwritten. This captures the viewport, not the full scrollable page.

### Commands

| Command | What it does |
| :--- | :--- |
| `mvn clean test` | Run argument validation tests without Chrome |
| `mvn exec:java` | Capture the default page |
| `mvn exec:java -Dexec.args="URL OUTPUT"` | Capture a custom page |

## Architecture

The CLI validates the URL, starts headless Chrome, writes the screenshot and closes the browser in a `finally` block. TestNG covers invalid arguments; CI also runs a real capture.

```text
src/
├── main/java/com/celikgumusdag/screenshot/ScreenshotCli.java
└── test/java/ScreenshotCliTest.java
docs/badges/     # README badges
icons/           # Project logo
```

## Versions

See [version notes](VERSIONS.md) and [contributors](CONTRIBUTORS.md).

## License

[MIT License](LICENSE)

## Support

<p align="center">Enjoying the project? You can support its development.</p>

<p align="center">
  <a href="https://github.com/sponsors/celikgumusdag"><img src="docs/sponsor.svg" alt="Sponsor me" width="180"></a>
</p>

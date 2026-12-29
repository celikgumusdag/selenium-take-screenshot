<div align="center">

# Selenium Take Screenshot

Capture web pages from the command line with Java and Selenium.

![Version](https://img.shields.io/badge/version-1.1.0-blue)
![Java](https://img.shields.io/badge/Java-17-orange)
![Selenium](https://img.shields.io/badge/Selenium-4-green)
![Maven](https://img.shields.io/badge/Maven-build-red)

</div>

## Overview

A small, cross-platform screenshot utility powered by headless Chrome. Supply a URL and an output path to save a PNG without opening a browser window.

## Features

- Headless Chrome with Selenium Manager driver resolution
- Configurable HTTP(S) URL and output path
- Automatic output directory creation
- Browser cleanup even when capture fails
- TestNG validation tests

## Requirements

- Java 17+
- Maven 3.8+
- Google Chrome installed
- Internet access for the target page and initial driver resolution

## Quick start

```bash
git clone https://github.com/celikgumusdag/selenium-take-screenshot.git
cd selenium-take-screenshot
mvn test
mvn exec:java
```

The default capture is saved to `tmp/screenshot.png`.

### Custom capture

```bash
mvn exec:java -Dexec.args="https://example.com screenshots/example.png"
```

| Argument | Default |
| --- | --- |
| URL | `https://www.google.com/` |
| Output path | `tmp/screenshot.png` |

The output is a viewport screenshot, not a full-page capture. Existing output files are overwritten.

## Project structure

```text
src/
  main/java/com/celikgumusdag/screenshot/ScreenshotCli.java
  test/java/ScreenshotCliTest.java
pom.xml
```

## Development

```bash
mvn clean test
```

Unit tests validate CLI arguments without launching Chrome. Run the CLI separately to verify a real browser capture.

## Technology

- Java 17
- Selenium WebDriver
- TestNG
- Apache Maven

## License

See the repository's license information.

---

<div align="center">Made by <a href="https://github.com/celikgumusdag">Çelik Gümüşdağ</a></div>

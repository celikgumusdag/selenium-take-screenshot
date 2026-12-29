# Contributing

Thanks for considering a contribution!

## Development environment

- JDK 27 or newer
- Apache Maven 3.10.3 or newer
- Google Chrome (needed for the end-to-end workflow; unit tests mock the browser)

## Set up

```bash
git clone https://github.com/celikgumusdag/selenium-take-screenshot.git
cd selenium-take-screenshot
mvn -B clean verify
```

## Workflow

1. Open an issue before making a substantial change.
2. Fork the repository and create a focused feature branch.
3. Keep production code small and responsibilities separated.
4. Add or update tests for behavior changes.
5. Update README or other documentation when commands or behavior change.
6. Run `mvn -B clean verify` before submitting a pull request.

## Quality expectations

- Keep the CLI, request model and browser automation responsibilities separate.
- Always close WebDriver resources, including on failure.
- Do not commit IDE metadata, build output, logs or local screenshots.
- Preserve the 100% JaCoCo production line-coverage gate. Do not exclude code just to satisfy it.
- Keep dependencies and GitHub Actions versions explicit and reviewed.

The JaCoCo HTML report is available at `target/site/jacoco/index.html`.

## Pull requests

Use the pull request template. Explain the motivation, summarize the implementation and list the verification you performed. CI must pass before merge.

By contributing, you agree that your contributions are licensed under the [MIT License](LICENSE).

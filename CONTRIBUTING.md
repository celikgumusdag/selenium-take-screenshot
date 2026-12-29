# Contributing

Contributions are welcome! Open an issue to discuss substantial changes before starting work.

## Requirements

- JDK 27
- Apache Maven 3.10.3
- Chrome for the end-to-end capture (Selenium Manager resolves the driver)

## Development

1. Fork the repository and create a feature branch.
2. Keep changes focused and follow the existing Java style.
3. Add or update tests for every changed behavior.
4. Run the quality gate:

```bash
mvn -B clean verify
```

JaCoCo requires 100% line coverage for the production bundle. The report is at
`target/site/jacoco/index.html`. This is a line-coverage gate, not a guarantee of
branch coverage or correctness. Do not exclude code merely to pass the gate.

## End-to-end capture

```bash
mvn exec:java -Dexec.args="https://example.com screenshots/example.png"
```

Unit tests mock Chrome; the GitHub Actions workflow also performs a real capture.

## Pull requests

- Explain the problem and the solution.
- Include relevant tests and documentation updates.
- Keep CI green and avoid committing generated screenshots or build output.
- Use clear, focused commit messages.

By contributing, you agree that your contributions are licensed under the [MIT License](LICENSE).

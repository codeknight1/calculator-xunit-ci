# Calculator Unit Tests + CI

Practice assignment: write JUnit tests for a Calculator and run them automatically with GitHub Actions.

## Project layout

- `src/main/java/com/roffer/Calculator.java` — calculator methods
- `src/test/java/com/roffer/CalculatorTest.java` — 5 JUnit 5 tests
- `.github/workflows/ci.yml` — CI pipeline (build + test on every push)

## Run tests locally (needs JDK 17 + Maven)

```bash
mvn test
```

## Push to GitHub

```bash
git init
git add .
git commit -m "Add calculator, JUnit tests, and GitHub Actions CI"
gh repo create calculator-xunit-ci --public --source=. --remote=origin --push
```

Then open the **Actions** tab and copy the success log for your Coursera submission.

# JUnit 5 Test Report - StudentGradeManager

## Summary
| Metric | Result |
|---|---|
| Total test cases executed | 18 |
| Passed | 18 |
| Failed | 0 |
| Skipped | 0 |
| Command | `mvn clean test` |
| Build result | BUILD SUCCESS |

## Coverage by task
- **Task 1 (basic):** addGrade, calculateAverage, getLetterGrade, getHighestGrade, getLowestGrade, isPassed (6 tests)
- **Task 2 (boundary):** grade 0, grade 100, pass at 60, fail at 59, letter cutoffs 90/80/70/60/59.9 (5 tests)
- **Task 3 (exceptions, assertThrows):** grade -10, grade 110, average on empty list, highest on empty list (4 tests), plus lowest on empty list and invalid average to getLetterGrade (2 bonus tests)
- **Task 4 (multiple operations):** grades 85, 90, 75, 95 -> count 4, average 86.25, highest 95, lowest 75, passed (1 test)

## Screenshots
![mvn clean test: 18 tests run, 0 failures, BUILD SUCCESS](test_results_passed.png)

## Failures encountered
No test failures. Setup issues only: Java and Maven had to be installed, and the tests were merged into a single
`StudentGradeManagerTest.java` inside a standard Maven layout (`src/test/java`) with a `pom.xml` for JUnit 5.

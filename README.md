# Grinding DSA

My solutions to data structures and algorithms problems, in Go and Java. Each solution has a test file that checks whether it's correct.

## Running the tests

### Go

Needs Go 1.27 or later. Run from the `Go` folder:

```bash
cd Go
go test ./two_sum
```

Use `go test ./...` to test every solution.

### Java

Needs JDK 22 or later (tested with 25). Run from the repo root:

```bash
java Java/two_sum/SolutionTest.java
```

## Adding a solution

### Go

1. Create `Go/<name>/solution.go` with `package solution` at the top, then the solution and any imports it needs.
2. Create `Go/<name>/solution_test.go`. Copy the one in `two_sum` as a starting point.

### Java

1. Create `Java/<name>/Solution.java` with `import java.util.*;` at the top, then the LeetCode `class Solution`.
2. Create `Java/<name>/SolutionTest.java`. Copy the one in `two_sum` as a starting point.

# Challenge 1: Java classes, constructors and input validation
February 12, 2027 | Friday 8:30–9:20 AM, ROZH 103 | 3%

## Scenario
Campus lab seat manager: Implement a LabSession class that records available seats without allowing invalid state.

## Requirements
- Constructor LabSession(int capacity) accepts 1–200 inclusive; otherwise throw IllegalArgumentException. Initial reservation count is zero.
- boolean reserve(int seats): return true and increase reserved when seats > 0 and seats ≤ remaining(); otherwise return false without changing state.
- int remaining(): return capacity minus reserved. Keep both fields private.

The constructor guard is provided; retain it. Focus on the class logic, not writing exception-handling code.

## Test instructions
Run from ch01/. Public tests are supplied and deliberately fail with the starter. Do not edit them. Add at least one team-authored meaningful test in the supplied team test file.

```sh
javac *.java
java ChallengeTests
java TeamTests
```

Boundary cases to consider: Exact-capacity reservation; zero or negative requests; invalid constructor capacity; failed reservation must not change state.

## Repository and submission

Follow [WORKFLOW.md](WORKFLOW.md) to create a student-owned private repository from this template. Invite your team, assigned TA and instructor; clone your own repository, branch from main, write and commit the initial code before requesting Copilot via an open PR. Record two reasoned review decisions in [AI_REVIEW.md](AI_REVIEW.md), make justified manual revisions, add a team-authored test and record contributions in [CONTRIBUTIONS.md](CONTRIBUTIONS.md). Submit repository link, PR link, initial SHA and full final pre-merge SHA through CourseLink using [SUBMISSION.md](SUBMISSION.md). Retain PR and branch history.

No AI-generated implementations, tests or fixes. If Copilot review is unavailable, inform your TA and use equivalent review concerns. See the handbook for the rubric (3% per challenge).

# Common workflow — ENGG*1420 W27

1. Open the current template link in CourseLink. Use this template → Create a new repository. Select a team member's personal account, name it ENGG1420-W27-CHNN-T### and select **Private**. Replace NN with 01–05 and T### with your group. Use the same 5–6-person team across challenges, but create a fresh private repository for each.
2. Settings → Collaborators: invite remaining team members, assigned TA and instructor. Confirm accepted access. Do not publish student code or share credentials.
3. Clone your team's own repository; it already has the unchanged starter on main. If template access fails, ask the TA for the CourseLink ZIP fallback and push the untouched starter to your own private main before branching.
```sh
git clone YOUR_TEAM_REPOSITORY_URL
cd ENGG1420-W27-CHNN-T###
git switch -c challenge-NN
# edit chNN/ without AI, run public tests, do not change public tests
git add chNN
git commit -m "CHNN student-authored initial solution"
git rev-parse HEAD
git push -u origin challenge-NN
```
4. Open a non-draft PR in your own repo, base main and compare challenge-NN. Enter initial SHA, roles and initial test outcomes. Request Copilot under Reviewers. Disable AI generation and completions. No automatic fixes.
5. Evaluate two review items in AI_REVIEW.md (comment links, reason, verification); if no eligible reviewer, delayed >5 minutes or insufficient comments, ask TA for substitute concerns and label honestly. No penalty for unavailable AI. Make justified manual changes, add meaningful team test and rerun tests. Complete CONTRIBUTIONS.md.
```sh
git add chNN AI_REVIEW.md CONTRIBUTIONS.md
git commit -m "CHNN respond to review and test"
git push
git rev-parse HEAD
```
6. Retain PR and branch. Merge via Create a merge commit, never squash/rebase/force-push. If merge blocked leave PR open. Copy full final pre-merge SHA. Submit repository URL, PR URL, initial SHA and final SHA using SUBMISSION.md to CourseLink by 9:20 AM (proposed); each member submits individual reflection. Grade only the submitted snapshots. Keep repository private and accessible through grading and regrade period.

Rubric (10): initial correctness 3; PR/Git trace 1; critical review 3; revision/testing 2; individual contribution 1. Each challenge = 3% of course grade.

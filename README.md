# Day 1 - Run Selenium tests in GitHub Actions

## 0. Check your tools (Terminal)
    java -version      # need 17+   (install: brew install --cask temurin@17)
    mvn -version       # need 3.9+  (install: brew install maven)
    git --version      # (install: xcode-select --install)

## 1. Run locally
    cd ~/Documents/SrSDET/Day1-GitHubActions-CI
    mvn clean test                   # opens Chrome
    mvn clean test -Dheadless=true   # no window, same as CI

## 2. Create the GitHub repo
On github.com (account harishcbhat@gmail.com): New repository named `srsdet-day1-ci`.
Leave "Add README" UNticked.

## 3. Push
    git init
    git config user.email "harishcbhat@gmail.com"
    git config user.name  "Harish Bhat"
    git add .
    git commit -m "Day 1: Selenium + GitHub Actions CI"
    git branch -M main
    git remote add origin https://github.com/<your-github-username>/srsdet-day1-ci.git
    git push -u origin main

When git asks for a password, paste a Personal Access Token
(GitHub > Settings > Developer settings > Tokens (classic), scopes: repo + workflow).

## 4. Watch it run
Open the repo's Actions tab. When the run finishes, download Artifacts > test-report.

## 5. Break it on purpose
In SmokeTest.java, change the expected heading text, then commit and push. The run goes red.
Change it back and push again to get green.

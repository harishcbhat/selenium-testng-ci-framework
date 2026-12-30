// Day 2: Jenkins pipeline for the same Selenium + TestNG project
pipeline {
    agent any                                        // run on any available Jenkins machine

    environment {
        CI = 'true'                                  // BaseTest sees this and runs Chrome headless
        PATH = "/opt/homebrew/bin:${env.PATH}"        // let Jenkins find mvn and java on your Mac
    }

    options {
        timeout(time: 15, unit: 'MINUTES')           // kill a stuck build
        buildDiscarder(logRotator(numToKeepStr: '10')) // keep only the last 10 builds
    }

    stages {
        stage('Build') {
            steps {
                sh 'mvn -B clean test-compile'       // compile code + tests, no tests run yet
            }
        }

        stage('Test') {
            steps {
                // keep going even if tests fail, so the Report stage still runs
                sh 'mvn -B test -Dmaven.test.failure.ignore=true'
            }
        }

        stage('Report') {
            steps {
                junit 'target/surefire-reports/TEST-*.xml'   // test results + trend graph in Jenkins
                archiveArtifacts artifacts: 'target/surefire-reports/**',
                                 allowEmptyArchive: true    // downloadable report
            }
        }

        stage('Quality gate') {
            steps {
                script {
                    // the junit step marks the build UNSTABLE when any test fails
                    if (currentBuild.result == 'UNSTABLE') {
                        error('Quality gate FAILED: one or more tests failed') // turn it red
                    }
                    echo 'Quality gate PASSED: all tests green'
                }
            }
        }
    }

    post {
        always  { echo "Build finished: ${currentBuild.currentResult}" }
        failure { echo 'Open Test Result in the left menu to see what broke' }
    }
}

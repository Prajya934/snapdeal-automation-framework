pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    options {
        skipDefaultCheckout()
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '10'))
        timeout(time: 30, unit: 'MINUTES')
    }

    parameters {
        choice(name: 'TEST_SUITE',
               choices: ['SMOKE', 'BDD', 'REGRESSION'],
               description: 'Choose the Snapdeal automation suite')
        choice(name: 'EXECUTION_MODE', choices: ['local', 'grid'],
               description: 'Local Windows browser or Docker Selenium Grid')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox'],
               description: 'Browser to execute the tests')
    }

    stages {
        stage('Checkout') {
            steps {
                deleteDir()
                checkout scm
            }
        }

        stage('Verify Tools') {
            steps {
                bat 'java -version'
                bat 'git --version'
                bat 'mvn -version'
            }
        }

        stage('Verify Selenium Grid') {
            when {
                expression { params.EXECUTION_MODE == 'grid' }
            }
            steps {
                bat 'powershell.exe -NoProfile -NonInteractive -Command "$ErrorActionPreference = \'Stop\'; $status = Invoke-RestMethod -Uri \'http://127.0.0.1:4444/status\' -TimeoutSec 15; if (-not $status.value.ready) { throw \'Selenium Grid is not ready\' }; Write-Host \'Selenium Grid is ready\'"'
            }
        }

        stage('Execute Tests') {
            steps {
                script {
                    def mode = params.EXECUTION_MODE ?: 'local'
                    def browser = params.BROWSER ?: 'chrome'
                    def headless = (mode == 'local')
                    if (!(mode in ['local', 'grid']) || !(browser in ['chrome', 'firefox'])) {
                        error 'Unsupported execution mode or browser'
                    }
                    def common = "-B -Dheadless=${headless} -Dbrowser=${browser} -DexecutionMode=${mode} -DbrowserCloseDelay=0 -DfailIfNoTests=true"
                    echo "Execution mode: ${mode}; Browser: ${browser}"
                    def selection = params.TEST_SUITE ?: 'SMOKE'
                    def command

                    switch (selection) {
                        case 'BDD':
                            command = 'mvn clean test -Dtest=com.prajwal.snapdeal.runners.CucumberTestRunner'
                            break
                        case 'REGRESSION':
                            command = 'mvn clean test -Dsurefire.suiteXmlFiles=master-testng.xml'
                            break
                        default:
                            command = 'mvn clean test -Dsurefire.suiteXmlFiles=parallel-testng.xml -DreportPath=reports/ParallelAutomationReport.html'
                    }

                    bat "call ${command} ${common}"
                }
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'reports/**,screenshots/**,target/surefire-reports/**',
                             allowEmptyArchive: true
            junit testResults: 'target/surefire-reports/TEST-*.xml',
                  allowEmptyResults: true
        }
        success {
            echo 'Snapdeal automation pipeline completed successfully.'
        }
        unsuccessful {
            echo 'Review the console output, test results and archived reports.'
        }
    }
}

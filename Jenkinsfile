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

        stage('Execute Tests') {
            steps {
                script {
                    def common = '-B -Dheadless=true -Dbrowser=chrome -DbrowserCloseDelay=0 -DfailIfNoTests=true'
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

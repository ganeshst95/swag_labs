pipeline {
    agent any
    tools { maven 'Maven3'; jdk 'JDK17' }
    options { timestamps(); timeout(time: 45, unit: 'MINUTES'); buildDiscarder(logRotator(numToKeepStr: '20')) }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser')
        choice(name: 'SUITE',   choices: ['regression', 'smoke'],       description: 'Maven profile')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run headless')
    }

    stages {
        stage('Checkout') { steps { checkout scm } }
        stage('Test') {
            steps {
                sh "mvn -B clean test -P${params.SUITE} -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS}"
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
            publishHTML(target: [reportDir: 'reports', reportFiles: 'ExtentReport.html', reportName: 'Extent Report',
                                 keepAll: true, alwaysLinkToLastBuild: true, allowMissing: true])
            archiveArtifacts artifacts: 'reports/**, screenshots/**', allowEmptyArchive: true
        }
    }
}

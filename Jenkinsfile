pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                url: 'https://github.com/sahils1201/Quicko_tests.git'
            }
        }

        stage('Run TestNG Tests') {
            steps {
                dir('selenium-java') {
                    sh 'mvn clean test'
                }
            }
        }
    }

    post {
    always {
        archiveArtifacts artifacts: 'selenium-java/target/surefire-reports/**/*'

        publishTestNGResults(
            testResultsPattern: 'selenium-java/target/surefire-reports/testng-results.xml'
        )
    }

    success {
        echo 'Build Successful'
    }

    failure {
        echo 'Build Failed'
    }
}
}
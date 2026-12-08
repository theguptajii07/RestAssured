pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Run Rest Assured Tests') {
            steps {
                withCredentials([
                        string(credentialsId: 'BASE_URI', variable: 'base_Uri'),
                        string(credentialsId: 'BEARER_TOKEN', variable: 'bearer_token')
                ]) {
                    sh 'mvn -B -Dmaven.test.failure.ignore=true clean test'
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml'
        }
    }
}

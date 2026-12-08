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
                withCredentials([file(credentialsId: 'DOTENV_FILE', variable: 'ENV_FILE')]) {
                    sh 'cp "$ENV_FILE" .env'
                    sh 'mvn -B -Dmaven.test.failure.ignore=true clean test'
                    sh 'rm -f .env'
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

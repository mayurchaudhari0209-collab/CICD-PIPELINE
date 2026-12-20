pipeline {
    agent any

    tools {
        jdk 'jdk'
        maven 'maven3'
    }

    environment {
        SCANNER_HOME = tool 'sonar-scanner'
    }

    stages {

        stage('Git Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/mayurchaudhari0209-collab/CICD-PIPELINE.git'
            }
        }

        stage('Code Compile') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('sonar-scanner') {
                    sh '''
                        $SCANNER_HOME/bin/sonar-scanner \
                        -Dsonar.projectName=new \
                        -Dsonar.java.binaries=target/classes \
                        -Dsonar.projectKey=new
                    '''
                }
            }
        }

        stage('Code Build') {
            steps {
                sh 'mvn clean install'
            }
        }

        stage('Docker Build & Push') {
            steps {
                script {
                    withDockerRegistry(
                        credentialsId: 'docker-cred',
                        url: 'https://index.docker.io/v1/'
                    ) {
                        sh 'docker build -t mayur11001/my-pipeline:latest .'
                        sh 'docker push mayur11001/my-pipeline:latest'
                    }
                }
            }
        }

        stage('Deploy to Kubernetes') {
            steps {
                sh 'kubectl apply -f k8s/deployment.yaml'
                sh 'kubectl rollout restart deployment/demoapp'
                sh 'kubectl rollout status deployment/demoapp'
            }
        }
    }
}

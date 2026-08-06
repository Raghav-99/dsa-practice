pipeline {
    // Run everything on an agent that has JDK + Maven (identified by label).
    // Alternative: use a Docker image so the agent only needs Docker installed.
    agent {
        label 'built-in'
    }

    // Uncomment to run inside a container instead of a labeled agent:
    // agent {
    //     docker {
    //         image 'maven:3.9-eclipse-temurin-17'
    //         args  '-v $HOME/.m2:/root/.m2'   // cache local repo between builds
    //     }
    // }

    options {
        buildDiscarder(logRotator(numToKeepStr: '3'))
        timeout(time: 30, unit: 'MINUTES')
    }
    tools {
        maven 'mvn3.9.16'
    }
    environment {
        // -B batch mode (no color/progress spam), skip Maven update check noise
        MAVEN_ARGS = '-B -ntp'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build (reactor)') {
            // One command builds BOTH modules in dependency order.
            steps {
                sh "mvn ${MAVEN_ARGS} clean install -DskipTests"
            }
        }

        stage('Test') {
            // Runs tests across both modules; reactor handles ordering.
            steps {
                sh "mvn ${MAVEN_ARGS} test"
            }
            post {
                always {
                    // Collect JUnit reports from every module.
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }
    }

    post {
        success { echo 'Build succeeded.' }
        failure { echo 'Build failed — check the failing stage above.' }
    }
}

def call(Map config = [:]) {

    String buildAgent = config.get(
        'agentLabel', 'linux && java21'
    )

    String applicationName = config.get(
        'applicationName', 'spring-boot-app'
    )

    int buildTimeout = config.get(
        'timeoutMinutes', 15
    ) as int

    int retention = config.get(
        'buildRetention', 10
    ) as int

    pipeline {

        agent {
            label "${buildAgent}"
        }

        options {
            timestamps()
            skipDefaultCheckout()
            disableConcurrentBuilds(abortPrevious: true)

            timeout(
                time: buildTimeout,
                unit: 'MINUTES'
            )

            buildDiscarder(
                logRotator(numToKeepStr: "${retention}")
            )
        }

        environment {
            APP_NAME = "${applicationName}"
        }

        stages {

            stage('Checkout') {
                steps {
                    retry(3) {
                        deleteDir()
                        checkout scm
                    }

                    sh 'chmod +x mvnw'
                }
            }

            stage('Build Information') {
                steps {
                    echo "Application: ${env.APP_NAME}"
                    echo "Node: ${env.NODE_NAME}"
                    echo "Branch: ${env.BRANCH_NAME}"
                    echo "Commit: ${env.GIT_COMMIT}"
                    echo "PR ID: ${env.CHANGE_ID}"
                    echo "PR Target: ${env.CHANGE_TARGET}"
                }
            }

            stage('Java CI') {
                steps {
                    javaCI()
                }
            }
        }

        post {

            success {
                echo "CI successful for ${env.APP_NAME}"
            }

            failure {
                echo "CI failed for ${env.APP_NAME}"
            }

            aborted {
                echo "CI aborted for ${env.APP_NAME}"
            }

            cleanup {
                deleteDir()
            }
        }
    }
}
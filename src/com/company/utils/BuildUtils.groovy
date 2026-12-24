package com.company.utils

class BuildUtils implements Serializable {

    private final def steps

    BuildUtils(steps) {
        this.steps = steps
    }

    void printBuildInfo() {
        steps.echo "Node: ${steps.env.NODE_NAME}"
        steps.echo "Build Number: ${steps.env.BUILD_NUMBER}"
        steps.echo "Job Name: ${steps.env.JOB_NAME}"
        steps.echo "Workspace: ${steps.env.WORKSPACE}"
    }

    void verifyJava() {
        steps.sh 'java -version'
    }

    void buildMaven() {
        steps.sh './mvnw -B clean verify'
    }

    void archiveJar() {
        steps.archiveArtifacts(
            artifacts: 'target/*.jar',
            fingerprint: true
        )
    }

    void publishTestResults() {
        steps.junit(
            testResults: 'target/surefire-reports/*.xml',
            allowEmptyResults: true
        )
    }
}
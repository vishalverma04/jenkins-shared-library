package com.company.utils

class BuildUtils implements Serializable {

    private final def steps
    private final Map config

    BuildUtils(steps, Map config) {
        this.steps = steps
        this.config = config
    }

    void printBuildInfo() {
        steps.echo "Node: ${steps.env.NODE_NAME}"
        steps.echo "Build: ${steps.env.BUILD_NUMBER}"
        steps.echo "Job: ${steps.env.JOB_NAME}"
        steps.echo "Application: ${config.applicationType}"
        steps.echo "Expected Java: ${config.javaVersion}"
    }

    void verifyJava() {
        steps.sh 'java -version'
    }

    void buildMaven() {
        steps.sh "${config.maven.command} -B ${config.maven.goals}"
    }

    void archiveJar() {
        steps.archiveArtifacts(
            artifacts: config.artifacts.path,
            fingerprint: config.artifacts.fingerprint
        )
    }

    void publishTestResults() {
        steps.junit(
            testResults: config.testing.reportPath,
            allowEmptyResults: config.testing.allowEmptyResults
        )
    }

    void validateEnvironment() {

    String script = steps.libraryResource(
        'scripts/validate-environment.sh'
    )

    steps.writeFile(
        file: 'validate-environment.sh',
        text: script
    )

    steps.sh 'sh validate-environment.sh'
    }
}
def call(Map config = [:]) {

    String mavenCommand = config.get('mavenCommand', './mvnw')
    String goals = config.get('goals', 'clean verify')
    String artifactPath = config.get('artifactPath', 'target/*.jar')
    String testReportPath = config.get(
        'testReportPath',
        'target/surefire-reports/*.xml'
    )

    echo "Building Java application"
    echo "Maven goals: ${goals}"

    try {
        sh "${mavenCommand} -B ${goals}"

        archiveArtifacts(
            artifacts: artifactPath,
            fingerprint: true
        )
    } finally {
        junit(
            testResults: testReportPath,
            allowEmptyResults: true
        )
    }
}
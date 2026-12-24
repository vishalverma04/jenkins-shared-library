import com.company.utils.BuildUtils

def call() {

    echo "Company CI Library - Version 1.1.0"

    def content = libraryResource('config/settings.json')

    Map config = readJSON(
        text: content,
        returnPojo: true
    )

    def utils = new BuildUtils(this, config)

    utils.printBuildInfo()
    utils.validateEnvironment()
    try {
        utils.buildMaven()
        utils.archiveJar()
    } finally {
        utils.publishTestResults()
    }
}
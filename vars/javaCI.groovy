import com.company.utils.BuildUtils

def call() {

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
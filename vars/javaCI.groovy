import com.company.utils.BuildUtils

def call() {

    def utils = new BuildUtils(this)

    utils.printBuildInfo()
    utils.verifyJava()

    try {
        utils.buildMaven()
        utils.archiveJar()
    } finally {
        utils.publishTestResults()
    }
}
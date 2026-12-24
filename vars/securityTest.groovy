import jenkins.model.Jenkins

def call() {
    echo 'Testing Jenkins sandbox restrictions'

    def instance = Jenkins.get()

    echo "Jenkins version: ${instance.getVersion()}"
}
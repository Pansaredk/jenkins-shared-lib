def call(String env) {
    if (env == "prod") {
        sh "echo Deploying to Production..."
    } else {
        sh "echo Deploying to Dev..."
    }
}
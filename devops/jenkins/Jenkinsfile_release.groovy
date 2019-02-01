@Library('uni-pipeline-libs') _

uni.mavenBuild {


    stage("Preparing release"){
        def project = uni.checkout()
        uni.addLabel "REL-${project.version - '-SNAPSHOT'}"

        uni.validateBranchBuild(project.version)
    }

    stage("Maven verify") {
        uni.mvn "verify"
    }

    uni.branch("develop") {
        stage("Release") {
            uni.mvn "gitflow:release"
            // NotifyTeams...
        }
    }

}
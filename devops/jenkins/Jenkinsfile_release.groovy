@Library('uni-pipeline-libs') _

uni.mavenBuild {


    stage("Preparing release"){
        def project = uni.checkout()
        echo "Releasing from project version ${project.version}"
        def candidateVersion = "${project.version}".replace("-SNAPSHOT","")
        uni.addLabel "REL-${candidateVersion}"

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
@Library('uni-pipeline-libs') _

uni.mavenBuild {


    stage("Checkout") {
        def project = uni.checkout()
        def candidateVersion = "${project.version}".replace("-SNAPSHOT", "")
        uni.addLabel "Release-${candidateVersion}"

        uni.validateBranchBuild(project.version)
        sh "git checkout develop"
    }

    stage("Maven verify") {
        uni.mvn "verify"
    }

    stage("Release") {
        uni.mvn "-X gitflow:release -DargLine=\"-s devops/maven/maven-settings.xml\""
        // NotifyTeams...
    }

}
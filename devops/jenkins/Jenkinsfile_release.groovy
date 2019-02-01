@Library('uni-pipeline-libs') _

uni.mavenBuild {


    stage("Checkout") {
        bitbucket.checkout("uni-apps-subscription-sandbox", "*/develop")
        def project = readMavenPom file: 'pom.xml'
        def candidateVersion = "${project.version}".replace("-SNAPSHOT", "")
        uni.addLabel "Release-${candidateVersion}"

        uni.validateBranchBuild(project.version)
    }

    stage("Maven verify") {
        uni.mvn "verify"
    }

    stage("Release") {
        uni.mvn "-X gitflow:release"
        // NotifyTeams...
    }

}
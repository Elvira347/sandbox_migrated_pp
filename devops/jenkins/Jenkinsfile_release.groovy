@Library('uni-pipeline-libs') _
properties([
        parameters([
                choice(name: 'REL_TYPE', choices: 'patch\nminor\nmajor'),
        ])
])

// First time guard
if (!params.containsKey('REL_TYPE')) {
    error "Mis-aligned set of parameters. Please try to run the job again"
}

uni.mavenBuild {

    office.notifyTeamsOnFailure {

        def project = uni.checkout()

        uni.validateBranchBuild(project.version)

        stage("Prepare release") {


            // Pre-release checks
            // Add enforcer plugin in a pre-merge profile?
            // 3.0.0 stuff available, but no release after M2 'mvn enforcer:enforce -Drules=requireReleaseDeps'

            sh "git config --global user.email 'noreply@nets.eu'"
            sh "git config --global user.name 'Jenkins'"
            sh "git config --global push.default simple"


        }

        stage("Create release") {
            sh "git checkout master"
            sh "git merge develop --no-ff"

            def pom = uni.semanticVersion "${params.REL_TYPE}"
            uni.addLabel "${pom.version}"


            // Commit and tag after verify
            sh "git add ."
            uni.mvn "clean verify"
            sh "git commit -m '[release] Release version $pom.version'"
            sh "git tag '$pom.version'"

            // Back to develop
            sh "git checkout develop"
            sh "git merge master --no-ff"

            pom = uni.semanticVersion 'snapshot'

            // commit after verify
            sh "git add ."
            uni.mvn "clean verify"
            sh "git commit -m '[release] Next version $pom.version'"

        }

        stage("Commit release") {
            def credentials = uniEnvironment.getCurrent().jenkinsSSH
            sshagent([credentials]) {
                sh "git push origin --all"
                sh "git push origin master --tags"
            }
        }

    }
}
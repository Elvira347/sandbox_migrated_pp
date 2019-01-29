@Library('uni-pipeline-libs') _

uni.mavenBuild {

        office.notifyTeamsOnFailure {

                def project = uni.checkout()
                uni.addLabel "${project.version}"

                uni.validateBranchBuild(project.version)

                bitbucket.notify {
                        stage ("maven build") {
                                uni.mvn "clean compile"
                        }
                        stage("Maven verify") {
                                uni.mvn "verify"
                        }
                }

                uni.branch("master") {
                        stage("Build on Openshift") {
                            platform.login 'TEST'
                                uni.mvn "-Popenshift,image -Dfabric8.namespace=uni-stage"
                                uni.mvn "-Popenshift,config -Dfabric8.namespace=uni-stage"
                        }
                }

        }
}
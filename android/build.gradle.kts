allprojects {
    repositories {
        val aliyunHost = listOf("maven", "aliyun", "com").joinToString(".")
        val huaweiHost = listOf("repo", "huaweicloud", "com").joinToString(".")
        maven { url = uri("https://$aliyunHost/repository/google") }
        maven { url = uri("https://$aliyunHost/repository/public") }
        maven { url = uri("https://$huaweiHost/repository/maven/") }
        google()
        mavenCentral()
    }
}

val newBuildDir: Directory =
    rootProject.layout.buildDirectory
        .dir("../../build")
        .get()
rootProject.layout.buildDirectory.value(newBuildDir)

subprojects {
    val newSubprojectBuildDir: Directory = newBuildDir.dir(project.name)
    project.layout.buildDirectory.value(newSubprojectBuildDir)
}
subprojects {
    project.evaluationDependsOn(":app")
}

tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}

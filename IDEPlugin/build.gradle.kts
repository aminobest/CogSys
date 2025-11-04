plugins {
    id("java")
    id("org.jetbrains.intellij") version "1.12.0"
}

group = "com.contextAdaptiveSystem"
version = "1.0.23.0312"

repositories {
    maven { url = uri("https://nexus.bsdn.org/content/groups/public/") }
    maven { url = uri("https://maven.aliyun.com/repository/public") }
    mavenCentral()
}

dependencies {
    implementation("com.theokanning.openai-gpt3-java:service:0.18.2")
    implementation("uk.com.robust-it:cloning:1.9.12") // to remove?
}



// Configure Gradle IntelliJ Plugin
// Read more: https://plugins.jetbrains.com/docs/intellij/tools-gradle-intellij-plugin.html
intellij {
    version.set("2021.3.2")
    type.set("IC") // Target IDE Platform
    plugins.set(listOf("com.intellij.java"))


}


tasks {
    // Set the JVM compatibility versions
    withType<JavaCompile> {
        sourceCompatibility = "11"
        targetCompatibility = "11"
    }


}

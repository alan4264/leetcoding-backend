import org.springframework.boot.gradle.tasks.run.BootRun
import java.util.Properties


plugins {
    java
    id("org.springframework.boot") version "3.3.4"
    id("io.spring.dependency-management") version "1.1.6"
}

repositories {
    mavenCentral()
    mavenLocal()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("io.github.cdimascio:dotenv-java:3.0.0")
    implementation("com.alan.tools:java-tools:0.1.0")
    implementation("org.jsoup:jsoup:1.18.1")

    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34")
    runtimeOnly("mysql:mysql-connector-java:8.0.33")
    developmentOnly("org.springframework.boot:spring-boot-devtools")

    // For testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.1")
}

// Project settings.
val projectProperties = Properties().apply {
    load(rootDir.resolve("project.properties").inputStream())
}
setVersion(projectProperties.getProperty("version"))
java.toolchain.languageVersion.set(JavaLanguageVersion.of(projectProperties.getProperty("javaVersion")))

// Modify existing gradle tasks.
tasks.named<BootRun>("bootTestRun") {
    jvmArgs = listOf("-Dspring.profiles.active=development")
}
tasks.named<Test>("test") {
    useJUnitPlatform()
}

// Create custom gradle tasks.
tasks.register("Build") {
    group = projectProperties.getProperty("customGradleGroup")
    dependsOn("bootJar")
}
tasks.register("RunDevelopmentServer") {
    group = projectProperties.getProperty("customGradleGroup")
    dependsOn("bootTestRun")
}
tasks.register("Test") {
    group = projectProperties.getProperty("customGradleGroup")
    dependsOn("test")
}

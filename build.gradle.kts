import org.gradle.internal.classpath.Instrumented.systemProperty
import org.springframework.boot.gradle.tasks.run.BootRun

plugins {
    java
    id("org.springframework.boot") version "3.3.4"
    id("io.spring.dependency-management") version "1.1.6"
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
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
    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34")
    runtimeOnly("mysql:mysql-connector-java:8.0.33")
    developmentOnly("org.springframework.boot:spring-boot-devtools")

    // For testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.11.1")
}

// Modify original gradle tasks
//tasks.named<DefaultTask>("build") {
//    systemProperty("spring.profiles.active", "production")
//}

tasks.named<BootRun>("bootRun") {
    systemProperties["spring.profiles.active"] = "production"
}

tasks.named<BootRun>("bootTestRun") {
    systemProperty("spring.profiles.active", "testing")
}

tasks.named<Test>("test") {
    systemProperties["spring.profiles.active"] = "testing"
    useJUnitPlatform()
}

// Create custom gradle tasks
tasks.register("runApp") {
    group = "popular"
    description = "Runs the Spring Boot app in production environment."
    dependsOn("bootRun")
}

tasks.register("runTestingApp") {
    group = "popular"
    description = "Runs the Spring Boot app in testing environment."
    dependsOn("bootTestRun")
}

tasks.register("runTests") {
    group = "popular"
    description = "Runs tests."
    dependsOn("test")
}

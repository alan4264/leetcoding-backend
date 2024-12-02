import org.gradle.internal.classpath.Instrumented.systemProperty
import org.springframework.boot.gradle.tasks.bundling.BootJar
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

// Modify some original gradle tasks.
tasks.named<BootJar>("bootJar") {
    archiveBaseName.set("leetcoding-backend")
    archiveVersion.set("0.0.0")
}
tasks.named<BootRun>("bootTestRun") {
    environment["SPRING_PROFILES_ACTIVE"] = "development"
}
tasks.named<Test>("test") {
    environment["SPRING_PROFILES_ACTIVE"] = "development"
    useJUnitPlatform()
}

// Create some custom gradle tasks.
tasks.register("createJar") {
    group = "popular"
    dependsOn("bootJar")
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

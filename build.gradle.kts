import org.springframework.boot.gradle.tasks.run.BootRun;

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
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("io.github.cdimascio:dotenv-java:3.0.0")
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
    runtimeOnly("mysql:mysql-connector-java:8.0.33")
    developmentOnly("org.springframework.boot:spring-boot-devtools")

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.named<BootRun>("bootRun") {
    systemProperties["spring.profiles.active"] = "production";
}

tasks.register("run") {
    group = "popular"
    description = "Runs gradle's bootRun task."
    dependsOn("bootRun")
}

tasks.named<Test>("test") {
    systemProperties["spring.profiles.active"] = "testing";
    useJUnitPlatform()
}

tasks.register("runTests") {
    group = "popular"
    description = "Runs gradle's test task."
    dependsOn("test")
}

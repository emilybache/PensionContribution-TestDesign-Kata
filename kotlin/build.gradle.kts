plugins {
    kotlin("jvm") version "2.2.0"
}

group = "org.sammancoaching"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("io.mockk:mockk:1.13.11")
    testImplementation("com.approvaltests:approvaltests:25.4.3")
}

tasks.test {
    useJUnitPlatform()
    // the starting test class is empty: don't fail the build because no tests were found
    failOnNoDiscoveredTests = false
}
kotlin {
    jvmToolchain(21)
}
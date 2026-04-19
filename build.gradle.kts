plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktor)
    id("org.jetbrains.kotlin.plugin.serialization") version "2.3.0"
}

group = "com.tatarinov"
version = "0.0.1"

application {
    mainClass = "com.tatarinov.ApplicationKt"
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.logback.classic)
    implementation(libs.ktor.server.core)
    implementation("io.ktor:ktor-server-core:3.4.2")
    implementation("io.ktor:ktor-server-core:3.4.2")
    implementation("io.ktor:ktor-server-core:3.4.2")
    testImplementation(libs.ktor.server.test.host)
    testImplementation(libs.kotlin.test.junit)
    implementation("io.ktor:ktor-serialization-kotlinx-json:$ktor")
    implementation("io.ktor:ktor-server-content-negotiation:$ktor")

    implementation("org.jetbrains.exposed:exposed-core:1.1.1")
    implementation("org.jetbrains.exposed:exposed-jdbc:1.1.1")
    implementation("org.jetbrains.exposed:exposed-dao:1.1.1")
    implementation("org.postgresql:postgresql:42.7.7")

    // build.gradle.kts
    implementation("io.ktor:ktor-server-auth:${ktor}")
    implementation("io.ktor:ktor-server-auth-jwt:${ktor}")

    implementation("org.mindrot:jbcrypt:0.4")
    implementation("com.google.api-client:google-api-client:2.2.0")

}

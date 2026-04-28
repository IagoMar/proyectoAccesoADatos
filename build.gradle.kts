plugins {
    kotlin("jvm") version "2.3.0"
    application
}
application {
    mainClass.set("org.example.MainKt")
}

repositories {
    mavenCentral()
}


dependencies {
    testImplementation(kotlin("test"))
}
group = "org.example"
version = "1.0-SNAPSHOT"

tasks.test {
    useJUnitPlatform()
}
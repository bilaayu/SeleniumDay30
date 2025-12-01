plugins {
    java
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Selenium
    testImplementation("org.seleniumhq.selenium:selenium-java:4.19.1")

    // WebDriverManager
    testImplementation("io.github.bonigarcia:webdrivermanager:5.7.0")

    // JUnit Jupiter
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
}

tasks.test {
    useJUnitPlatform()
}

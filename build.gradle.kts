plugins {
    application
    id("com.gradleup.shadow") version "8.3.1"
}

application.mainClass = "dev.genyo.bot.Main"
group = "dev.genyo.bot"
version = "1.0.0"

val jdaVersion = "6.5.0" //
val dotenv_version = "3.0.0"
val logback_version = "1.5.13"

repositories {
    mavenCentral()
}

dependencies {
    implementation("net.dv8tion:JDA:$jdaVersion")
    implementation("ch.qos.logback:logback-classic:${logback_version}")
    implementation("io.github.cdimascio:dotenv-java:${dotenv_version}")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.isIncremental = true

    // Set this to the version of java you want to use,
    // the minimum required for JDA is 1.8
    sourceCompatibility = "1.8"
}
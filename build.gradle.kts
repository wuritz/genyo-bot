plugins {
    application
    id("com.gradleup.shadow") version "8.3.1"
}

application.mainClass = "dev.genyo.bot.Main"
group = "dev.genyo.bot"
version = "1.0.0"

repositories {
    mavenCentral()

    maven { url = uri("https://repo.jenkins-ci.org/public/") }
}

val jdaVersion = "6.5.0" //
val dotenvVersion = "3.0.0"
val logbackVersion = "1.5.13"
val githubapiVersion = "2.0-rc.6"

dependencies {
    implementation("net.dv8tion:JDA:$jdaVersion")
    implementation("ch.qos.logback:logback-classic:${logbackVersion}")
    implementation("io.github.cdimascio:dotenv-java:${dotenvVersion}")
    implementation("org.kohsuke:github-api:${githubapiVersion}")
    implementation("com.infradna.tool:bridge-method-annotation:1.31")

}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.isIncremental = true

    sourceCompatibility = "1.8"
}
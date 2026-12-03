plugins {
    id("com.android.application") version "9.5.1" apply false
    id("org.jetbrains.kotlin.android") version "2.4.10" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.10" apply false
}

// Путь проекта содержит кириллицу — на Windows JVM может неверно читать
// @argfile с не-ASCII путями, поэтому сборку выносим в ASCII-директорию.
val asciiBuildRoot = providers.gradleProperty("app.buildDir").orNull
    ?: if (rootDir.path.any { it.code > 127 }) {
        "${System.getProperty("java.io.tmpdir")}/bitlab-app-build"
    } else {
        null
    }

asciiBuildRoot?.let { base ->
    allprojects {
        layout.buildDirectory.set(file("$base/${project.name}"))
    }
}

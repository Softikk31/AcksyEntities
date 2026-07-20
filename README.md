Этот проект создан для [Acksy](https://github.com/Softikk31/Acksy) и [AcksyBackend](https://github.com/Softikk31/AcksyBackend), а также для пользовательских клиент-приложений.

# Установка:
```kt
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}
```

**Kotlin multiplatform:**
```kt
dependencies {
    implementation("com.github.Softikk31.AcksyEntities:acksy-entities:1.0.0")
}
```

**JVM:**
```kt
dependencies {
    implementation("com.github.Softikk31.AcksyEntities:acksy-entities-jvm:1.0.0")
}
```

**Android:**
```kt
dependencies {
    implementation("com.github.Softikk31.AcksyEntities:acksy-entities-android:1.0.0")
}
```

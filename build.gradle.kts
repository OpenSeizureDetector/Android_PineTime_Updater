@file:Suppress("GradleDependency")

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // Declare the plugins and their versions. `apply false` means they are not applied
    // to the root project itself, but are made available for sub-projects to use.
    id("com.android.application") version "8.7.3" apply false
    id("org.jetbrains.kotlin.android") version "2.1.0" apply false
    id("com.google.dagger.hilt.android") version "2.51.1" apply false
    id("com.google.devtools.ksp") version "2.1.0-1.0.29" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.1.0" apply false
}

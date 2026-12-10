// Top-level build file where you can add configuration options common to all subprojects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.compose.compiler) apply false

    //ksp
    id("com.google.devtools.ksp") version "2.3.2" apply false

    //serialization plugin
    kotlin("plugin.serialization") version "2.0.0"
}

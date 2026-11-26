// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false

    //new - enable libs.plugins.ksp
    alias {libs.plugins.ksp} apply false
    //help room generate db code ^
    //alias helps look up a plugin you have added in the files
}
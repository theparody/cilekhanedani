import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }

android {
    namespace = "tr.com.febihub.cilek"; compileSdk = 36
    defaultConfig {
        // Oyun tamamlanana kadar ayrı uygulama olarak kurulur, asıl oyunun kaydına dokunmaz.
        applicationId = "tr.com.febihub.cilekhanedani.deneme"
        minSdk = 26; targetSdk = 36; versionCode = 1; versionName = "deneme-1"
    }
    signingConfigs { create("cilek") { storeFile = rootProject.file("eski-2d/app/cilek.keystore"); storePassword = "cilek123"; keyAlias = "cilek"; keyPassword = "cilek123" } }
    buildTypes {
        getByName("debug") { signingConfig = signingConfigs.getByName("cilek") }
        getByName("release") { isMinifyEnabled = true; isShrinkResources = true; proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt")); signingConfig = signingConfigs.getByName("cilek") }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    lint { checkReleaseBuilds = false }
}
// Sayfa ve biçim dosyası HTML oyunundan olduğu gibi alınır; iki sürüm hep aynı kalır.
val sayfa = tasks.register<Copy>("sayfaAl") { from("../3D") { include("index.html", "stil.css", "kapak-*.webp"); rename("index.html", "oyun.html") }; into(layout.buildDirectory.dir("sayfa")) }
android.sourceSets["main"].assets.srcDir(layout.buildDirectory.dir("sayfa"))
tasks.named("preBuild") { dependsOn(sayfa) }

dependencies { implementation(project(":kural")) }
kotlin { compilerOptions { jvmTarget.set(JvmTarget.JVM_17) } }

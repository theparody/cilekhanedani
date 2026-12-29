import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.application")
}

fun ayar(ad: String) = project.property(ad) as String

android {
    namespace = "tr.com.febihub.cilek"
    compileSdk { version = release(37) { minorApiLevel = 2 } }

    defaultConfig {
        applicationId = "tr.com.febihub.cilekhanedani" // değişirse yeni APK eskisinin üstüne kurulmaz
        minSdk = 26
        targetSdk = 36
        versionCode = ayar("surumKodu").toInt()
        versionName = ayar("surumAdi")
    }

    // telefon: yayınlanan APK. sanal: yalnızca GitHub'daki sanal telefonda denemek için.
    flavorDimensions += "cihaz"
    productFlavors {
        create("telefon") { dimension = "cihaz"; ndk { abiFilters += "arm64-v8a" } }
        create("sanal") { dimension = "cihaz"; ndk { abiFilters += "x86_64" } }
    }

    // Sabit imza: her sürüm aynı anahtarla imzalanır, bu yüzden üstüne kurulur ve kayıt korunur.
    signingConfigs {
        create("cilek") {
            storeFile = file("cilek.keystore")
            storePassword = "cilek123"
            keyAlias = "cilek"
            keyPassword = "cilek123"
        }
    }
    buildTypes {
        getByName("debug") { signingConfig = signingConfigs.getByName("cilek") }
        getByName("release") { isMinifyEnabled = false; signingConfig = signingConfigs.getByName("cilek") }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    packaging { jniLibs { useLegacyPackaging = true } } // motor sıkıştırılmış durur, APK küçülür
    androidResources { ignoreAssetsPattern = "!*.py" }
    lint { checkReleaseBuilds = false }
}

kotlin { compilerOptions { jvmTarget.set(JvmTarget.JVM_17) } }

// Oyunun kendisi: 3D klasörü değiştirilmeden APK'nın içine konur.
abstract class OyunuKopyala : DefaultTask() {
    @get:InputDirectory @get:PathSensitive(PathSensitivity.RELATIVE) abstract val kaynak: DirectoryProperty
    @get:OutputDirectory abstract val cikti: DirectoryProperty
    @TaskAction fun kopyala() {
        val hedef = cikti.get().asFile.resolve("oyun"); hedef.deleteRecursively(); hedef.mkdirs()
        kaynak.get().asFile.listFiles().orEmpty().filter { it.isFile && it.extension != "py" }.forEach { it.copyTo(hedef.resolve(it.name)) }
        check(hedef.resolve("index.html").exists()) { "3D/index.html yok" }
    }
}
val oyunuKopyala = tasks.register<OyunuKopyala>("oyunuKopyala") { kaynak.set(rootProject.layout.projectDirectory.dir("3D")) }
androidComponents { onVariants { v -> v.sources.assets?.addGeneratedSourceDirectory(oyunuKopyala, OyunuKopyala::cikti) } }

dependencies {
    "telefonImplementation"("org.mozilla.geckoview:geckoview-arm64-v8a:${ayar("geckoSurumu")}")
    "sanalImplementation"("org.mozilla.geckoview:geckoview-x86_64:${ayar("geckoSurumu")}")
}

tasks.register("motorSurumu") {
    val ad = configurations.named("telefonReleaseRuntimeClasspath")
    doLast { ad.get().resolvedConfiguration.resolvedArtifacts.filter { it.moduleVersion.id.group == "org.mozilla.geckoview" }.forEach { println("GECKO=" + it.moduleVersion.id.version) } }
}

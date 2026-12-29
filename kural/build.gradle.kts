plugins { id("org.jetbrains.kotlin.jvm") }
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
java { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }

tasks.register<JavaExec>("karsilastir") { classpath = sourceSets["test"].runtimeClasspath; mainClass.set("karsilastir.KarsilastirKt"); args = (project.findProperty("a") as String? ?: "").split(" ") }

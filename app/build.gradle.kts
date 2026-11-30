
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.serialization)
}

// Leer las credenciales desde local.properties
val localProperties = Properties()
val localPropertiesFile = rootProject.file("local.properties")

if (localPropertiesFile.exists()) {
    localPropertiesFile.inputStream().use { input ->
        localProperties.load(input)
    }
}

// Obtener propiedades de Supabase
fun getLocalProperty(name: String): String {
    return localProperties.getProperty(name, "")
        .replace("\\", "\\\\")
        .replace("\"", "\\\"")
}

android {
    namespace = "com.example.noticias_vdrssemanal_revista"

    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.noticias_vdrssemanal_revista"

        minSdk = 34
        targetSdk = 37

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"

        // Credenciales de Supabase
        buildConfigField(
            "String",
            "SUPABASE_URL",
            "\"${getLocalProperty("SUPABASE_URL")}\""
        )

        buildConfigField(
            "String",
            "SUPABASE_ANON_KEY",
            "\"${getLocalProperty("SUPABASE_ANON_KEY")}\""
        )
    }
    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf(
                    "androidx.**",
                    "kotlin.**",
                    "kotlinx.**"
                )
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    // Dependencias originales
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    // Supabase
    implementation(platform(libs.supabase.bom))
    implementation(libs.supabase.postgrest)
    // Cliente HTTP
    implementation(libs.ktor.client.android)
    // Serialización JSON
    implementation(libs.kotlinx.serialization.json)
    // Glide para imágenes
    implementation(libs.glide)
}

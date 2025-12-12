package extension

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.ApplicationProductFlavor
import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.ProductFlavor

enum class FlavorDimension {
    Environment
}

enum class Flavor(val dimension: FlavorDimension, val applicationIdSuffix: String? = null) {
    DEV(FlavorDimension.Environment, ".dev"),
    STAGING(FlavorDimension.Environment, ".staging"),
    PROD(FlavorDimension.Environment)
}

/**
 * ⚙️ Configures product flavors for a Kotlin Multiplatform Android module.
 *
 * This function ensures that:
 * - All flavors defined in [Flavor] enum are created.
 * - Each flavor is assigned the proper dimension (`Environment`).
 * - A `BASE_URL` build config field is set per flavor, allowing environment-specific URLs.
 * - Application-specific settings, like `applicationIdSuffix`, are applied if the module is an Android application.
 *
 * 💡 Useful for **multi-environment apps** (e.g., DEV, STAGING, PROD) to centralize flavor configuration.
 *
 * @param commonExtension The [CommonExtension] instance used to configure flavors in Android modules.
 */
fun configureFlavors(
    commonExtension: CommonExtension<*, *, *, *, *, *>,
) {
    // ==========================
    // 🌐 Apply flavor dimensions
    // ==========================
    commonExtension.apply {
        flavorDimensions += FlavorDimension.Environment.name // Add Environment dimension

        // ==========================
        // 🏷 Create product flavors
        // ==========================
        productFlavors {
            Flavor.values().forEach { flavor ->
                create(flavor.name) {
                    dimension = flavor.dimension.name   // Assign flavor dimension

                    // ==========================
                    // 🌐 Set flavor-specific BASE_URL
                    // ==========================
                    buildConfigField("String", "BASE_URL", "\"${baseUrlMap[flavor]}\"")
                    // ==========================
                    // 🤖 Set applicationIdSuffix for Android app modules
                    // ==========================
                    if (this@apply is ApplicationExtension && this is ApplicationProductFlavor) {
                        if (flavor.applicationIdSuffix != null) {
                            applicationIdSuffix = flavor.applicationIdSuffix
                        }
                    }
                }
            }
        }
    }
}
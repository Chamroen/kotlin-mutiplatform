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

fun configureFlavors(
    commonExtension: CommonExtension<*, *, *, *, *, *>,
) {
    commonExtension.apply {
        flavorDimensions += FlavorDimension.Environment.name
        productFlavors {
            Flavor.values().forEach {
                create(it.name) {
                    dimension = it.dimension.name

                    buildConfigField("String", "BASE_URL", "\"${baseUrlMap[it]}\"")

                    if (this@apply is ApplicationExtension && this is ApplicationProductFlavor) {
                        if (it.applicationIdSuffix != null) {
                            applicationIdSuffix = it.applicationIdSuffix
                        }
                    }
                }
            }
        }
    }
}
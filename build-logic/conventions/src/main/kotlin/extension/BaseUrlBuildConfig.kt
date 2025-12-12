package extension

object BaseBuildConfig {
    const val BASE_DEV_URL = "http://api-plb.finig.asia/v1/api/"
    const val BASE_STAGING_URL = "http://api-plb.finig.asia/v1/api/"
    const val BASE_PROD_URL = "http://api-plb.finig.asia/v1/api/"
}

enum class BaseUrlBuildConfig(val url: String) {
    BASE_DEV_URL(BaseBuildConfig.BASE_DEV_URL),
    BASE_STAGING_URL(BaseBuildConfig.BASE_STAGING_URL),
    BASE_PROD_URL(BaseBuildConfig.BASE_PROD_URL)
}
val baseUrlMap: Map<Flavor, String> = mapOf(
    Flavor.DEV to BaseUrlBuildConfig.BASE_DEV_URL.url,
    Flavor.STAGING to BaseUrlBuildConfig.BASE_STAGING_URL.url,
    Flavor.PROD to BaseUrlBuildConfig.BASE_PROD_URL.url
)

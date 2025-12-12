import com.android.build.api.dsl.ApplicationExtension
import extension.setUpConfigureFlavors
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class SharedKmpFlavorsPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        extensions.configure<ApplicationExtension> {
            setUpConfigureFlavors(this)
        }
    }
}
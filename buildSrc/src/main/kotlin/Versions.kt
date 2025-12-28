import java.io.File
import java.util.Properties

// 루트 gradle.properties에서 버전 읽기
object Versions {
    private val props = Properties().apply {
        File("gradle.properties").takeIf { it.exists() }?.inputStream()?.use { load(it) }
    }

    val java = props.getProperty("javaVersion", "21").toInt()
    val kotlin: String = props.getProperty("kotlinVersion", "1.9.25")
    val springBoot: String = props.getProperty("springBootVersion", "3.5.9")
    val springDependencyManagement: String = props.getProperty("springDependencyManagementVersion", "1.1.7")
    val springCloud: String = props.getProperty("springCloudVersion", "2025.0.0")
}

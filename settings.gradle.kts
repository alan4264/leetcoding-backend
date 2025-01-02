import java.util.Properties


val projectProperties = Properties().apply {
    load(rootDir.resolve("project.properties").inputStream())
}

rootProject.name = projectProperties.getProperty("name")

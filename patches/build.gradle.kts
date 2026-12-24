group = "me.toidicakhia"

patches {
    about {
        name = "Shopee ID patches"
        description = "Remove ads, privacy and login fixes for Shopee Indonesia (com.shopee.id). " +
            "Slimmed-down fork of toidicakhia's patches."
        source = "https://github.com/andikapramudya-project/shopee-id-patches"
        author = "andikapramudya-project (patches by toidicakhia)"
        contact = "https://github.com/andikapramudya-project/shopee-id-patches/issues"
        website = "https://github.com/andikapramudya-project/shopee-id-patches"
        license = "GPL-3.0 + AGPL-3.0-or-later"
    }
}

// Separate configuration so gson is available at runtime for the
// generatePatchesList task but never bundled into the APK.
val patchListGeneratorClasspath = configurations.create("patchListGeneratorClasspath")

dependencies {
    implementation(libs.morphe.patches.library)
    compileOnly(libs.gson)
    patchListGeneratorClasspath(libs.gson)

    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly(libs.junit.jupiter.engine)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks {
    test {
        useJUnitPlatform()
    }
    register<JavaExec>("generatePatchesList") {
        description = "Build patch with patch list"

        // Must not depend on "build": re-running "jar" here overwrites the patches file
        // after "buildAndroid" has merged classes.dex into it.
        dependsOn(classes)

        classpath = sourceSets["main"].runtimeClasspath + patchListGeneratorClasspath
        mainClass.set("util.PatchListGeneratorKt")
    }
}

package app.jc3901.patches.expedia.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    const val PACKAGE_NAME = "com.expedia.bookings"

    val COMPATIBILITY_EXPEDIA = Compatibility(
        name = "Expedia",
        packageName = PACKAGE_NAME,
        // APKMirror ships Expedia as a bundle (APKM).
        apkFileType = ApkFileType.APKM,
        appIconColor = 0x191E3B,
        targets = listOf(
            AppTarget(version = "2026.46.0"),
            AppTarget(version = null, isExperimental = true),
        )
    )
}

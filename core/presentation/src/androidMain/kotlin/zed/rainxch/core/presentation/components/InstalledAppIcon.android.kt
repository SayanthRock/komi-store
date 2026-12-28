package zed.rainxch.core.presentation.components

import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.os.Build
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.core.graphics.drawable.toBitmap
import kotlin.math.max
import kotlin.math.roundToInt

private const val TAG = "InstalledAppIcon"

@Composable
actual fun InstalledAppIcon(
    packageName: String,
    appName: String,
    modifier: Modifier,
    apkFilePath: String?,
    avatarFallbackUrl: String?,
) {
    val packageManager = LocalContext.current.packageManager
    val iconBitmap =
        remember(packageName, apkFilePath, packageManager) {
            resolveInstalledIcon(packageManager, packageName)
                ?: apkFilePath?.let { resolveApkIcon(packageManager, it) }
        }

    if (iconBitmap != null) {
        Image(
            bitmap = iconBitmap,
            contentDescription = appName,
            modifier = modifier,
        )
    } else {
        FallbackAppIcon(appName = appName, avatarFallbackUrl = avatarFallbackUrl, modifier = modifier)
    }
}

internal fun resolveInstalledIcon(
    packageManager: PackageManager,
    packageName: String,
): ImageBitmap? =
    try {
        packageManager
            .getApplicationIcon(packageName)
            .toCappedBitmap()
            .asImageBitmap()
    } catch (t: Throwable) {
        Log.w(TAG, "failed to load installed icon for $packageName", t)
        null
    }

private fun resolveApkIcon(
    packageManager: PackageManager,
    apkFilePath: String,
): ImageBitmap? =
    try {
        val info = getPackageArchiveInfoCompat(packageManager, apkFilePath)
        val appInfo = info?.applicationInfo ?: return null
        appInfo.sourceDir = apkFilePath
        appInfo.publicSourceDir = apkFilePath
        appInfo
            .loadIcon(packageManager)
            ?.toCappedBitmap()
            ?.asImageBitmap()
    } catch (t: Throwable) {
        Log.w(TAG, "failed to load icon from APK at $apkFilePath", t)
        null
    }

private fun getPackageArchiveInfoCompat(
    packageManager: PackageManager,
    apkFilePath: String,
) = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
    packageManager.getPackageArchiveInfo(
        apkFilePath,
        PackageManager.PackageInfoFlags.of(0L),
    )
} else {
    @Suppress("DEPRECATION")
    packageManager.getPackageArchiveInfo(apkFilePath, 0)
}

private const val MAX_ICON_PX = 192

private fun Drawable.toCappedBitmap(): android.graphics.Bitmap {
    val intrinsicWidth = intrinsicWidth
    val intrinsicHeight = intrinsicHeight
    if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
        return toBitmap(MAX_ICON_PX, MAX_ICON_PX)
    }
    val scale = MAX_ICON_PX.toFloat() / max(intrinsicWidth, intrinsicHeight)
    if (scale >= 1f) return toBitmap(intrinsicWidth, intrinsicHeight)
    return toBitmap(
        (intrinsicWidth * scale).roundToInt().coerceAtLeast(1),
        (intrinsicHeight * scale).roundToInt().coerceAtLeast(1),
    )
}

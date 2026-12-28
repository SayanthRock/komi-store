package zed.rainxch.core.domain.utils

import kotlin.time.Instant

private const val DAY_MS = 24L * 60L * 60L * 1000L

fun isUpdateDelaySatisfied(
    latestReleasePublishedAt: String?,
    delayDays: Int,
    nowEpochMillis: Long,
): Boolean {
    if (delayDays <= 0) return true
    val publishedAt = latestReleasePublishedAt ?: return false
    val publishedMillis =
        try {
            Instant.parse(publishedAt).toEpochMilliseconds()
        } catch (_: IllegalArgumentException) {
            return false
        }
    return nowEpochMillis - publishedMillis >= delayDays.toLong() * DAY_MS
}

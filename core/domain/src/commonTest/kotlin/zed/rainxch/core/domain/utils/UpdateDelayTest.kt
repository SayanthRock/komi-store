package zed.rainxch.core.domain.utils

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlin.time.Instant

class UpdateDelayTest {
    private val published = "2026-12-20T00:00:00Z"
    private val publishedMillis = Instant.parse(published).toEpochMilliseconds()
    private val dayMs = 24L * 60L * 60L * 1000L

    @Test
    fun zero_delay_always_allows() {
        assertTrue(isUpdateDelaySatisfied(null, 0, publishedMillis))
    }

    @Test
    fun release_younger_than_delay_is_held() {
        assertFalse(isUpdateDelaySatisfied(published, 3, publishedMillis + 2 * dayMs))
        assertTrue(isUpdateDelaySatisfied(published, 3, publishedMillis + 3 * dayMs))
    }

    @Test
    fun unknown_publish_date_is_held_when_delay_set() {
        assertFalse(isUpdateDelaySatisfied(null, 3, publishedMillis + 30 * dayMs))
        assertFalse(isUpdateDelaySatisfied("not-a-date", 3, publishedMillis + 30 * dayMs))
    }
}

package zed.rainxch.core.domain.utils

import kotlin.test.Test
import kotlin.test.assertEquals

class PackageSearchQueriesTest {
    @Test
    fun package_name_adds_owner_repo_and_last_segment_queries() {
        assertEquals(
            listOf("影梭", "zcshou/gogogo", "gogogo"),
            packageSearchQueries("影梭", "com.zcshou.gogogo"),
        )
    }

    @Test
    fun blank_label_still_searches_by_package() {
        assertEquals(
            listOf("example/app", "app"),
            packageSearchQueries(" ", "org.example.app"),
        )
    }
}

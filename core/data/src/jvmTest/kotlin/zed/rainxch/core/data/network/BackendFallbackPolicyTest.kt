package zed.rainxch.core.data.network

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BackendFallbackPolicyTest {
    @Test
    fun backend_404_falls_back_to_github_even_signed_out() {
        assertTrue(shouldFallbackToGithubOrRethrow(BackendException(404), isSignedIn = false))
        assertTrue(shouldFallbackToGithubOrRethrow(BackendException(404), isSignedIn = true))
    }

    @Test
    fun auth_errors_only_fall_back_when_signed_in() {
        assertFalse(shouldFallbackToGithubOrRethrow(BackendException(401), isSignedIn = false))
        assertTrue(shouldFallbackToGithubOrRethrow(BackendException(403), isSignedIn = true))
    }

    @Test
    fun backend_server_errors_fall_back() {
        assertTrue(shouldFallbackToGithubOrRethrow(BackendException(502), isSignedIn = false))
    }
}

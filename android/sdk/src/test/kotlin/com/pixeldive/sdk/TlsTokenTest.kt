package com.pixeldive.sdk

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class TlsTokenTest {
    @Test
    fun blankTokenIsAllowedOnAnyUrl() {
        requireTlsForToken("http://files.example", null)
        requireTlsForToken("http://files.example", "  ")
        requireLoopbackForInsecureToken("files.example", null)
        requireLoopbackForInsecureToken("files.example", " ")
    }

    @Test
    fun httpsAndLoopbackKeepTheToken() {
        requireTlsForToken("https://files.example/v1", "secret")
        requireTlsForToken("http://localhost/x", "secret")
        requireTlsForToken("http://127.0.0.1/", "secret")
        requireTlsForToken("http://[::1]/", "secret")
        requireLoopbackForInsecureToken("localhost", "secret")
        requireLoopbackForInsecureToken("127.0.0.1", "secret")
        requireLoopbackForInsecureToken("::1", "secret")
    }

    @Test
    fun offHostCleartextIsRefused() {
        val rest =
            assertThrows<IllegalArgumentException> {
                requireTlsForToken("http://files.example", "secret")
            }
        val grpc =
            assertThrows<IllegalArgumentException> {
                requireLoopbackForInsecureToken("files.example", "secret")
            }
        assertEquals(rest.message, grpc.message)
    }
}

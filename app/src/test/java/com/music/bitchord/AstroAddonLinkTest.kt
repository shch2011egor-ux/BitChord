package com.music.bitchord

import com.music.bitchord.data.sources.addon.AddonUrlCodec
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AstroAddonLinkTest {
    @Test
    fun bothShareSchemesKeepTheOriginalAddress() {
        val url = "https://example.org/music/?a=1&b=2"
        val payload = AddonUrlCodec.encode(url)
        for (scheme in listOf("astromusic-addon", "bitchord-addon")) {
            assertEquals(url, AddonUrlCodec.resolve("$scheme://#$payload"))
            assertEquals(url, AddonUrlCodec.resolve("$scheme://?c=$payload"))
        }
        assertEquals(url, AddonUrlCodec.resolve(url))
    }

    @Test
    fun unsupportedSchemesAreNotDecoded() {
        val payload = AddonUrlCodec.encode("https://example.org/test")
        assertNull(AddonUrlCodec.decode("other://#$payload"))
        assertNull(AddonUrlCodec.decode("astromusic-addon://" + AddonUrlCodec.encode("file:///data")))
    }
}

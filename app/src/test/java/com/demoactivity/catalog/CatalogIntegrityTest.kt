package com.demoactivity.catalog

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogIntegrityTest {
    @Test
    fun everyDemoIdHasExactlyOneCatalogEntry() {
        val ids = DemoIndex.entries.map { it.id }
        assertEquals(DemoId.entries.toSet(), ids.toSet())
        assertEquals(DemoId.entries.size, ids.size)
    }

    @Test
    fun everyCategoryIsRepresented() {
        val categories = DemoIndex.entries.map { it.category }.toSet()
        assertEquals(DemoCategory.entries.toSet(), categories)
    }

    @Test
    fun sourcesPointAtGithub() {
        DemoIndex.entries.forEach { meta ->
            assertTrue(meta.sourceUrl.startsWith("https://github.com/"))
        }
    }
}

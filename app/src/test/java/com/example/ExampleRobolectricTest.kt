package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.BiharDistrictsData
import com.example.data.model.CertificateType
import com.example.util.BiharSevaUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun `read app name string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Bihar Seva", appName)
    }

    @Test
    fun `verify bihar districts and administrative hierarchy`() {
        val districts = BiharDistrictsData.districts
        assertTrue(districts.size >= 10)

        val patna = BiharDistrictsData.getDistrictByName("Patna")
        assertNotNull(patna)
        assertEquals("पटना", patna?.nameHi)
        assertTrue(patna?.subDivisions?.isNotEmpty() == true)

        val firstSub = patna?.subDivisions?.firstOrNull()
        assertNotNull(firstSub)
        assertTrue(firstSub?.blocks?.isNotEmpty() == true)
    }

    @Test
    fun `verify rtps reference number generator`() {
        val refNo = BiharSevaUtils.generateRtpsRefNo("BRCCO")
        assertTrue(refNo.startsWith("BRCCO/2026/"))
        assertEquals(17, refNo.length)
    }

    @Test
    fun `verify hindi transliteration suggestions`() {
        val hindiName = BiharSevaUtils.suggestHindi("Rahul Kumar Sharma")
        assertEquals("राहुल कुमार शर्मा", hindiName)

        val hindiName2 = BiharSevaUtils.suggestHindi("Amit Singh")
        assertEquals("अमित सिंह", hindiName2)
    }

    @Test
    fun `verify statutory delivery rules`() {
        assertEquals(10, CertificateType.RESIDENCE.deliveryDays)
        assertEquals(10, CertificateType.INCOME.deliveryDays)
        assertEquals(10, CertificateType.CASTE.deliveryDays)
        assertEquals(21, CertificateType.NCL.deliveryDays)
        assertEquals("BRCCO", CertificateType.RESIDENCE.officialPrefix)
        assertEquals("BICCO", CertificateType.INCOME.officialPrefix)
    }
}

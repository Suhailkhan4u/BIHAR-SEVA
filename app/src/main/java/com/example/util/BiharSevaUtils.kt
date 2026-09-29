package com.example.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

object BiharSevaUtils {

    const val RTPS_PORTAL_URL = "https://serviceonline.bihar.gov.in"
    const val RTPS_TRACK_URL = "https://serviceonline.bihar.gov.in"
    const val RTPS_HELPLINE = "18003456284"
    const val LOK_SHIKAYAT_HELPLINE = "18003456444"

    fun generateRtpsRefNo(prefix: String): String {
        val year = 2026
        val randomDigits = Random.nextInt(100000, 999999)
        return "$prefix/$year/$randomDigits"
    }

    fun formatDate(timestamp: Long): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH)
        return sdf.format(Date(timestamp))
    }

    fun formatDateTime(timestamp: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.ENGLISH)
        return sdf.format(Date(timestamp))
    }

    fun openRtpsPortal(context: Context) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(RTPS_PORTAL_URL))
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        } catch (_: Exception) {
        }
    }

    fun callHelpline(context: Context, number: String) {
        try {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        } catch (_: Exception) {
        }
    }

    // Quick transliteration suggestions for Bihar citizen names
    private val commonNameMap = mapOf(
        "rahul" to "राहुल",
        "kumar" to "कुमार",
        "kumari" to "कुमारी",
        "sharma" to "शर्मा",
        "verma" to "वर्मा",
        "yadav" to "यादव",
        "paswan" to "पासवान",
        "prasad" to "प्रसाद",
        "singh" to "सिंह",
        "devi" to "देवी",
        "ram" to "राम",
        "shyam" to "श्याम",
        "amit" to "अमित",
        "rohit" to "रोहित",
        "priya" to "प्रिया",
        "pooja" to "पूजा",
        "neha" to "नेहा",
        "anjali" to "अंजलि",
        "sita" to "सीता",
        "gita" to "गीता",
        "radha" to "राधा",
        "khatoon" to "खातून",
        "ansari" to "अंसारी",
        "alam" to "आलम",
        "khan" to "खान",
        "ali" to "अली",
        "md" to "मो०",
        "mohammad" to "मोहम्मद",
        "manoj" to "मनोज",
        "sanjay" to "संजय",
        "vijay" to "विजय",
        "ajay" to "अजय",
        "sunil" to "सुनील",
        "anil" to "अनिल",
        "dinesh" to "दिनेश",
        "mahesh" to "महेश",
        "suresh" to "सुरेश",
        "rajesh" to "राजेश",
        "rakesh" to "राकेश",
        "mukesh" to "मुकेश",
        "umesh" to "उमेश",
        "ravidas" to "रविदास",
        "manjhi" to "मांझी",
        "choudhary" to "चौधरी",
        "chaudhary" to "चौधरी",
        "kushwaha" to "कुशवाहा",
        "koeri" to "कोइरी",
        "kurmi" to "कुर्मी",
        "teli" to "तेली",
        "kanu" to "कानू",
        "mishra" to "मिश्रा",
        "jha" to "झा",
        "pandey" to "पांडेय",
        "tiwari" to "तिवारी",
        "shukla" to "शुक्ला",
        "dubey" to "दुबे",
        "rajput" to "राजपूत",
        "gupta" to "गुप्ता",
        "sahu" to "साहू",
        "patel" to "पटेल"
    )

    fun suggestHindi(englishText: String): String {
        val trimmed = englishText.trim()
        if (trimmed.isEmpty()) return ""
        val words = trimmed.split("\\s+".toRegex())
        val convertedWords = words.map { word ->
            commonNameMap[word.lowercase()] ?: transliterateWord(word)
        }
        return convertedWords.joinToString(" ")
    }

    private fun transliterateWord(word: String): String {
        val lower = word.lowercase()
        return commonNameMap[lower] ?: run {
            // Basic sound mapper fallback
            var res = lower
                .replace("sh", "श")
                .replace("ch", "च")
                .replace("th", "थ")
                .replace("dh", "ध")
                .replace("bh", "भ")
                .replace("kh", "ख")
                .replace("gh", "घ")
                .replace("ph", "फ")
                .replace("aa", "ा")
                .replace("ee", "ी")
                .replace("oo", "ू")
                .replace("k", "क")
                .replace("g", "ग")
                .replace("j", "ज")
                .replace("t", "त")
                .replace("d", "द")
                .replace("n", "न")
                .replace("p", "प")
                .replace("b", "ब")
                .replace("m", "म")
                .replace("y", "य")
                .replace("r", "र")
                .replace("l", "ल")
                .replace("v", "व")
                .replace("w", "व")
                .replace("s", "स")
                .replace("h", "ह")
                .replace("a", "ा")
                .replace("i", "ि")
                .replace("u", "ु")
                .replace("e", "े")
                .replace("o", "ो")
            res
        }
    }
}

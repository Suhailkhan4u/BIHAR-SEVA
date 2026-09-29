package com.example.data.model

enum class CertificateType(
    val id: String,
    val nameEn: String,
    val nameHi: String,
    val officialPrefix: String,
    val deliveryDays: Int,
    val statutoryFee: String,
    val descEn: String,
    val descHi: String,
    val requiredDocs: List<String>
) {
    RESIDENCE(
        id = "residence",
        nameEn = "Residence / Domicile Certificate",
        nameHi = "निवास प्रमाण पत्र",
        officialPrefix = "BRCCO",
        deliveryDays = 10,
        statutoryFee = "निःशुल्क (FREE)",
        descEn = "Proof of permanent or temporary residence in Bihar for government jobs, admissions, and welfare schemes.",
        descHi = "बिहार राज्य में स्थायी अथवा अस्थायी निवास का प्रमाण। सरकारी नौकरी, स्कूल-कॉलेज नामांकन एवं योजनाओं हेतु अनिवार्य।",
        requiredDocs = listOf(
            "Applicant Passport Photo (आवेदक का फोटो - max 50KB)",
            "Aadhaar Card / Voter ID (आधार कार्ड / मतदाता पहचान पत्र)",
            "Electricity Bill / Ration Card / Land Receipt (जमीन की रसीद या बिजली बिल)",
            "Self Declaration (स्व-घोषणा पत्र)"
        )
    ),
    INCOME(
        id = "income",
        nameEn = "Income Certificate",
        nameHi = "आय प्रमाण पत्र",
        officialPrefix = "BICCO",
        deliveryDays = 10,
        statutoryFee = "निःशुल्क (FREE)",
        descEn = "Annual family income certificate required for scholarships, college fee concessions, and ration card.",
        descHi = "परिवार की कुल वार्षिक आय का आधिकारिक प्रमाण। छात्रवृत्ति, शुल्क माफी, और राशन कार्ड हेतु आवश्यक।",
        requiredDocs = listOf(
            "Applicant Passport Photo (आवेदक का फोटो - max 50KB)",
            "Aadhaar Card (आधार कार्ड)",
            "Salary Slip / Land Revenue Receipt / Business statement",
            "Self Declaration of Annual Income (आय संबंधित स्व-घोषणा पत्र)"
        )
    ),
    CASTE(
        id = "caste",
        nameEn = "Caste Certificate",
        nameHi = "जाति प्रमाण पत्र",
        officialPrefix = "BCCCO",
        deliveryDays = 10,
        statutoryFee = "निःशुल्क (FREE)",
        descEn = "Certifies SC, ST, EBC (BC-1), BC-2 caste identity for reservation and age relaxation in state/central posts.",
        descHi = "अनुसूचित जाति, जनजाति, अत्यंत पिछड़ा वर्ग, पिछड़ा वर्ग आरक्षण एवं आयु सीमा छूट हेतु जाति प्रमाण।",
        requiredDocs = listOf(
            "Applicant Passport Photo (आवेदक का फोटो)",
            "Aadhaar Card (आधार कार्ड)",
            "Paternal Land Khatiyan / Land Receipt (पिता पक्ष का खतियान / जमीन रसीद)",
            "Self Declaration of Caste (जाति स्व-घोषणा पत्र)"
        )
    ),
    NCL(
        id = "ncl",
        nameEn = "Non-Creamy Layer (NCL)",
        nameHi = "क्रीमी लेयर रहित प्रमाण पत्र",
        officialPrefix = "BNCCO",
        deliveryDays = 21,
        statutoryFee = "निःशुल्क (FREE)",
        descEn = "For BC/EBC citizens with family income under ₹8 Lakhs for OBC quota in Bihar & Central jobs/UPSC/BPSC.",
        descHi = "पिछड़ा वर्ग/अत्यंत पिछड़ा वर्ग हेतु 8 लाख से कम वार्षिक आय वाले अभ्यर्थियों के लिए आरक्षण प्रमाण।",
        requiredDocs = listOf(
            "Recent Residence Certificate (हाल का निवास प्रमाण पत्र)",
            "Recent Income Certificate (हाल का आय प्रमाण पत्र)",
            "Recent Caste Certificate (हाल का जाति प्रमाण पत्र)",
            "Form XVI-A / Form XVII Self Declaration (प्रपत्र XVI-A / शपथ पत्र)",
            "Applicant Photo with Signature (फोटो एवं हस्ताक्षर)"
        )
    ),
    EWS(
        id = "ews",
        nameEn = "EWS Certificate (General Category)",
        nameHi = "आर्थिक रूप से कमजोर वर्ग (EWS)",
        officialPrefix = "BEWCO",
        deliveryDays = 15,
        statutoryFee = "निःशुल्क (FREE)",
        descEn = "10% reservation certificate for General category citizens fulfilling low income and asset criteria.",
        descHi = "सामान्य वर्ग के आर्थिक रूप से कमजोर नागरिकों हेतु 10% आरक्षण प्रमाण पत्र (वार्षिक आय < ₹8 लाख)।",
        requiredDocs = listOf(
            "Aadhaar Card of Applicant & Family (आधार कार्ड)",
            "Current Financial Year Income Certificate (आय प्रमाण पत्र)",
            "Residential Proof & Land ownership docs (जमीन के कागजात)",
            "Annexure-I Self Affidavit (परिशिष्ट-1 शपथ पत्र)"
        )
    ),
    CHARACTER(
        id = "character",
        nameEn = "Character / Police Certificate",
        nameHi = "चरित्र प्रमाण पत्र",
        officialPrefix = "BCHCO",
        deliveryDays = 14,
        statutoryFee = "निःशुल्क (FREE)",
        descEn = "Verification of police record issued by SP Office for arms license, government contractor or employment.",
        descHi = "पुलिस अधीक्षक (SP) कार्यालय द्वारा जारी आचरण व चरित्र सत्यापन प्रमाण पत्र।",
        requiredDocs = listOf(
            "Passport Size Photograph",
            "Aadhaar Card & Voter Card",
            "Address proof of past 2 years (पिछले 2 वर्षों के पते का प्रमाण)",
            "No Criminal Record Declaration"
        )
    )
}

enum class IssuingLevel(
    val id: String,
    val nameEn: String,
    val nameHi: String,
    val authorityEn: String,
    val authorityHi: String
) {
    REVENUE_OFFICER(
        id = "RO",
        nameEn = "Block / Revenue Officer Level (RO)",
        nameHi = "अंचल स्तर (राजस्व अधिकारी / CO)",
        authorityEn = "Revenue Officer / Circle Officer",
        authorityHi = "राजस्व अधिकारी / अंचलाधिकारी"
    ),
    SDO(
        id = "SDO",
        nameEn = "Sub-Divisional Officer Level (SDO)",
        nameHi = "अनुमंडल स्तर (SDO)",
        authorityEn = "Sub-Divisional Magistrate / SDO",
        authorityHi = "अनुमंडल दंडाधिकारी / अनुमंडल पदाधिकारी"
    ),
    DM(
        id = "DM",
        nameEn = "District Magistrate Level (DM)",
        nameHi = "जिला स्तर (DM)",
        authorityEn = "District Magistrate / Collector",
        authorityHi = "जिला पदाधिकारी / समाहर्ता"
    )
}

enum class LocalBodyType(val id: String, val nameEn: String, val nameHi: String) {
    GRAM_PANCHAYAT("GP", "Gram Panchayat", "ग्राम पंचायत"),
    NAGAR_NIGAM("NN", "Nagar Nigam (Municipal Corp)", "नगर निगम"),
    NAGAR_PARISHAD("NP", "Nagar Parishad", "नगर परिषद"),
    NAGAR_PANCHAYAT("NPan", "Nagar Panchayat", "नगर पंचायत")
}

enum class CasteCategory(val id: String, val nameEn: String, val nameHi: String) {
    EBC("EBC", "Extremely Backward Class (EBC / BC-1)", "अत्यंत पिछड़ा वर्ग (अनुसूची-1)"),
    BC("BC", "Backward Class (BC / BC-2)", "पिछड़ा वर्ग (अनुसूची-2)"),
    SC("SC", "Scheduled Caste (SC)", "अनुसूचित जाति (SC)"),
    ST("ST", "Scheduled Tribe (ST)", "अनुसूचित जनजाति (ST)"),
    GENERAL("GEN", "General / Unreserved", "सामान्य (अनारक्षित)")
}

data class TrackingStage(
    val titleEn: String,
    val titleHi: String,
    val isCompleted: Boolean,
    val isCurrent: Boolean,
    val dateString: String,
    val officerRole: String
)

package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [CertificateApplicationEntity::class, CitizenProfileEntity::class],
    version = 1,
    exportSchema = false
)
abstract class BiharSevaDatabase : RoomDatabase() {

    abstract fun certificateDao(): CertificateDao

    companion object {
        @Volatile
        private var INSTANCE: BiharSevaDatabase? = null

        fun getInstance(context: Context): BiharSevaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BiharSevaDatabase::class.java,
                    "bihar_seva_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateInitialData(database.certificateDao())
                }
            }
        }

        suspend fun populateInitialData(dao: CertificateDao) {
            // Seed a default citizen profile for instant one-tap drafting
            dao.insertProfile(
                CitizenProfileEntity(
                    profileLabel = "Self (स्वयं)",
                    isDefault = true,
                    fullNameEn = "Rahul Kumar Sharma",
                    fullNameHi = "राहुल कुमार शर्मा",
                    gender = "Male (पुरुष)",
                    mobile = "9876543210",
                    email = "rahul.bihar@gmail.com",
                    fatherName = "Ramashankar Sharma",
                    motherName = "Shanti Devi",
                    spouseName = "",
                    district = "Patna",
                    subDivision = "Patna Sadar (पटना सदर)",
                    block = "Phulwari Sharif",
                    localBodyType = "Nagar Nigam (Municipal Corp)",
                    panchayatOrWard = "Ward No. 14",
                    village = "Anisabad, Patna",
                    postOffice = "Anisabad",
                    policeStation = "Phulwari",
                    pinCode = "800002",
                    casteCategory = "BC",
                    casteName = "Kushwaha / Koeri (कुशवाहा / कोइरी)",
                    defaultAnnualIncome = 140000
                )
            )

            // Seed a sample submitted application showing RTPS progress
            val now = System.currentTimeMillis()
            dao.insertApplication(
                CertificateApplicationEntity(
                    applicationRefNo = "BRCCO/2026/089421",
                    certificateType = "RESIDENCE",
                    issuingLevel = "RO",
                    applicantNameEn = "Rahul Kumar Sharma",
                    applicantNameHi = "राहुल कुमार शर्मा",
                    gender = "Male",
                    mobile = "9876543210",
                    email = "rahul.bihar@gmail.com",
                    fatherName = "Ramashankar Sharma",
                    motherName = "Shanti Devi",
                    district = "Patna",
                    subDivision = "Patna Sadar (पटना सदर)",
                    block = "Phulwari Sharif",
                    localBodyType = "Nagar Nigam",
                    panchayatOrWard = "Ward No. 14",
                    village = "Anisabad",
                    postOffice = "Anisabad",
                    policeStation = "Phulwari",
                    pinCode = "800002",
                    casteCategory = "BC",
                    status = "READY", // ready for download
                    appliedDate = now - (6L * 24 * 60 * 60 * 1000),
                    expectedDeliveryDate = now + (4L * 24 * 60 * 60 * 1000),
                    remarks = "Digitally signed by Revenue Officer, Phulwari Anchal. Certificate ready for download.",
                    isDownloaded = true
                )
            )

            dao.insertApplication(
                CertificateApplicationEntity(
                    applicationRefNo = "BICCO/2026/110293",
                    certificateType = "INCOME",
                    issuingLevel = "RO",
                    applicantNameEn = "Rahul Kumar Sharma",
                    applicantNameHi = "राहुल कुमार शर्मा",
                    gender = "Male",
                    mobile = "9876543210",
                    email = "rahul.bihar@gmail.com",
                    fatherName = "Ramashankar Sharma",
                    motherName = "Shanti Devi",
                    district = "Patna",
                    subDivision = "Patna Sadar (पटना सदर)",
                    block = "Phulwari Sharif",
                    localBodyType = "Nagar Nigam",
                    panchayatOrWard = "Ward No. 14",
                    village = "Anisabad",
                    postOffice = "Anisabad",
                    policeStation = "Phulwari",
                    pinCode = "800002",
                    annualIncome = 140000,
                    incomeAgriculture = 40000,
                    incomeBusiness = 0,
                    incomeService = 0,
                    incomeOther = 100000,
                    status = "UNDER_REVIEW",
                    appliedDate = now - (2L * 24 * 60 * 60 * 1000),
                    expectedDeliveryDate = now + (8L * 24 * 60 * 60 * 1000),
                    remarks = "Field inquiry assigned to Revenue Inspector / हल्का कर्मचारी.",
                    isDownloaded = false
                )
            )
        }
    }
}

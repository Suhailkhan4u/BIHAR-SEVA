package com.example.data.model

data class BiharSubDivision(
    val name: String,
    val blocks: List<String>
)

data class BiharDistrict(
    val id: String,
    val nameEn: String,
    val nameHi: String,
    val subDivisions: List<BiharSubDivision>
)

object BiharDistrictsData {
    val districts: List<BiharDistrict> = listOf(
        BiharDistrict(
            id = "patna",
            nameEn = "Patna",
            nameHi = "पटना",
            subDivisions = listOf(
                BiharSubDivision("Patna Sadar (पटना सदर)", listOf("Patna Sadar", "Phulwari Sharif", "Sampatchak", "Danapur", "Khagaul")),
                BiharSubDivision("Danapur (दानापुर)", listOf("Danapur", "Maner", "Bihta")),
                BiharSubDivision("Barh (बाढ़)", listOf("Barh", "Bakhtiarpur", "Mokama", "Pandarak", "Ghoswari")),
                BiharSubDivision("Masaurhi (मसौढ़ी)", listOf("Masaurhi", "Punpun", "Dhanarua")),
                BiharSubDivision("Paliganj (पालीगंज)", listOf("Paliganj", "Dulhin Bazar", "Bikram")),
                BiharSubDivision("Patna City (पटना सिटी)", listOf("Fatuha", "Daniyawan", "Khusrupur"))
            )
        ),
        BiharDistrict(
            id = "gaya",
            nameEn = "Gaya",
            nameHi = "गया",
            subDivisions = listOf(
                BiharSubDivision("Gaya Sadar (गया सदर)", listOf("Gaya Town", "Bodhgaya", "Manpur", "Belaganj", "Wazirganj")),
                BiharSubDivision("Sherghati (शेरघाटी)", listOf("Sherghati", "Amas", "Dobhi", "Barachatti", "Guruwa")),
                BiharSubDivision("Tekari (टिकारी)", listOf("Tekari", "Konch", "Guraru", "Paraiya")),
                BiharSubDivision("Neemchak Bathani (नीमचक बथानी)", listOf("Atri", "Mohra", "Khizirsarai"))
            )
        ),
        BiharDistrict(
            id = "muzaffarpur",
            nameEn = "Muzaffarpur",
            nameHi = "मुजफ्फरपुर",
            subDivisions = listOf(
                BiharSubDivision("East Muzaffarpur (पूर्वी मुजफ्फरपुर)", listOf("Musahari", "Bochahan", "Gaighat", "Aurai", "Katra", "Bandra", "Dholi")),
                BiharSubDivision("West Muzaffarpur (पश्चिमी मुजफ्फरपुर)", listOf("Kanti", "Motipur", "Marwan", "Paroo", "Sahebganj", "Saraiya", "Minapur"))
            )
        ),
        BiharDistrict(
            id = "bhagalpur",
            nameEn = "Bhagalpur",
            nameHi = "भागलपुर",
            subDivisions = listOf(
                BiharSubDivision("Bhagalpur Sadar (भागलपुर सदर)", listOf("Jagdishpur", "Nathnagar", "Sabour", "Sultanganj", "Shahkund", "Goradih")),
                BiharSubDivision("Kahalgaon (कहलगांव)", listOf("Kahalgaon", "Pirpainti", "Sanokhar")),
                BiharSubDivision("Naugachia (नवगछिया)", listOf("Naugachia", "Bihpur", "Gopalpur", "Kharik", "Narayanpur", "Ismailpur"))
            )
        ),
        BiharDistrict(
            id = "darbhanga",
            nameEn = "Darbhanga",
            nameHi = "दरभंगा",
            subDivisions = listOf(
                BiharSubDivision("Darbhanga Sadar (दरभंगा सदर)", listOf("Darbhanga Sadar", "Bahadurpur", "Keoti", "Singhbara", "Jale", "Manigachhi")),
                BiharSubDivision("Benipur (बेनीपुर)", listOf("Benipur", "Baheri", "Alinagar", "Tardih")),
                BiharSubDivision("Biraul (बिरौल)", listOf("Biraul", "Ghanshyampur", "Kusheshwar Asthan", "Kiratpur"))
            )
        ),
        BiharDistrict(
            id = "nalanda",
            nameEn = "Nalanda",
            nameHi = "नालंदा",
            subDivisions = listOf(
                BiharSubDivision("Bihar Sharif (बिहारशरीफ)", listOf("Bihar Sharif", "Asthawan", "Rahui", "Noorsarai", "Harnaut", "Chandi")),
                BiharSubDivision("Rajgir (राजगीर)", listOf("Rajgir", "Silao", "Giriyak", "Islampur", "Ben")),
                BiharSubDivision("Hilsa (हिलसा)", listOf("Hilsa", "Ekangarsarai", "Parwalpur", "Karai Parsurai", "Nagar Nausa"))
            )
        ),
        BiharDistrict(
            id = "saran",
            nameEn = "Saran (Chapra)",
            nameHi = "सारण (छपरा)",
            subDivisions = listOf(
                BiharSubDivision("Chapra Sadar (छपरा सदर)", listOf("Chapra", "Revelganj", "Garkha", "Manjhi", "Jalalpur", "Nagra")),
                BiharSubDivision("Marhaura (मढ़ौरा)", listOf("Marhaura", "Amnour", "Taraiya", "Mashrakh", "Panapur", "Ishupur")),
                BiharSubDivision("Sonpur (सोनपुर)", listOf("Sonpur", "Dighwara", "Parsa", "Dariyapur"))
            )
        ),
        BiharDistrict(
            id = "begusarai",
            nameEn = "Begusarai",
            nameHi = "बेगूसराय",
            subDivisions = listOf(
                BiharSubDivision("Begusarai Sadar (बेगूसराय सदर)", listOf("Begusarai", "Barauni", "Matihani", "Shamho")),
                BiharSubDivision("Balia (बलिया)", listOf("Balia", "Sahebpur Kamal", "Dandari")),
                BiharSubDivision("Teghra (तेघड़ा)", listOf("Teghra", "Bachhwara", "Bhagwanpur", "Mansurchak")),
                BiharSubDivision("Bakhri (बखरी)", listOf("Bakhri", "Garhpura", "Naokothi", "Chhorahi")),
                BiharSubDivision("Manjhaul (मंझौल)", listOf("Cheria Bariarpur", "Chhorahi"))
            )
        ),
        BiharDistrict(
            id = "samastipur",
            nameEn = "Samastipur",
            nameHi = "समस्तीपुर",
            subDivisions = listOf(
                BiharSubDivision("Samastipur Sadar (समस्तीपुर सदर)", listOf("Samastipur", "Kalyanpur", "Warisnagar", "Khanpur", "Pusa", "Tajpur")),
                BiharSubDivision("Dalsinghsarai (दलसिंहसराय)", listOf("Dalsinghsarai", "Ujiarpur", "Bibhutipur", "Vidyapatinagar")),
                BiharSubDivision("Rosera (रोसड़ा)", listOf("Rosera", "Hasanpur", "Singhia", "Shivaji Nagar", "Bibhutipur")),
                BiharSubDivision("Patori (पटोरी)", listOf("Mohiuddin Nagar", "Mohanpur", "Patori"))
            )
        ),
        BiharDistrict(
            id = "vaishali",
            nameEn = "Vaishali (Hajipur)",
            nameHi = "वैशाली (हाजीपुर)",
            subDivisions = listOf(
                BiharSubDivision("Hajipur (हाजीपुर)", listOf("Hajipur", "Bidupur", "Lalganj", "Bhagwanpur", "Vaishali")),
                BiharSubDivision("Mahua (महुआ)", listOf("Mahua", "Jandaha", "Patedhi Belsar", "Chehrakalan", "Goraul")),
                BiharSubDivision("Mahnar (महनार)", listOf("Mahnar", "Sahdai Buzurg", "Desri", "Raghopur"))
            )
        ),
        BiharDistrict(
            id = "purnea",
            nameEn = "Purnea",
            nameHi = "पूर्णिया",
            subDivisions = listOf(
                BiharSubDivision("Purnea Sadar (पूर्णिया सदर)", listOf("Purnea East", "Kasba", "Jalalgarh", "K Nagar", "Srinagar")),
                BiharSubDivision("Banmankhi (बनमनखी)", listOf("Banmankhi", "Barhara Kothi")),
                BiharSubDivision("Dhamdaha (धमदाहा)", listOf("Dhamdaha", "Bhowanipur", "Rupauli")),
                BiharSubDivision("Baisi (बायसी)", listOf("Baisi", "Amour", "Baisa", "Dagarua"))
            )
        ),
        BiharDistrict(
            id = "rohtas",
            nameEn = "Rohtas (Sasaram)",
            nameHi = "रोहतास (सासाराम)",
            subDivisions = listOf(
                BiharSubDivision("Sasaram (सासाराम)", listOf("Sasaram", "Sheosagar", "Chenari", "Kargahar", "Nokha", "Tilouthu")),
                BiharSubDivision("Dehri (डेहरी)", listOf("Dehri", "Akhorigola", "Nauhatta", "Rohtas")),
                BiharSubDivision("Bikramganj (बिक्रमगंज)", listOf("Bikramganj", "Karakat", "Dinara", "Dawath", "Surajpura", "Sanjhauli"))
            )
        ),
        BiharDistrict(
            id = "east_champaran",
            nameEn = "East Champaran (Motihari)",
            nameHi = "पूर्वी चंपारण (मोतिहारी)",
            subDivisions = listOf(
                BiharSubDivision("Motihari Sadar (मोतिहारी सदर)", listOf("Motihari", "Turkaulia", "Piprakothi", "Kotwa", "Sugauli", "Banjaria")),
                BiharSubDivision("Raxaul (रक्सौल)", listOf("Raxaul", "Adapur", "Ramgarhwa", "Chauradano")),
                BiharSubDivision("Areraj (अरेराज)", listOf("Areraj", "Paharpur", "Harsidhi", "Sangrampur")),
                BiharSubDivision("Chakia (चकिया)", listOf("Chakia", "Kalyanpur", "Kesaria", "Mehsi")),
                BiharSubDivision("Dhaka (ढाका)", listOf("Dhaka", "Chiraiya", "Ghorasahan", "Banka"),),
                BiharSubDivision("Pakridayal (पकड़ीदयाल)", listOf("Pakridayal", "Phenhara", "Madhuban", "Tetaria"))
            )
        ),
        BiharDistrict(
            id = "west_champaran",
            nameEn = "West Champaran (Bettiah)",
            nameHi = "पश्चिमी चंपारण (बेतिया)",
            subDivisions = listOf(
                BiharSubDivision("Bettiah Sadar (बेतिया सदर)", listOf("Bettiah", "Majhaulia", "Chanpatia", "Bairia", "Nautan")),
                BiharSubDivision("Bagaha (बगहा)", listOf("Bagaha-1", "Bagaha-2", "Ramnagar", "Thakaraha", "Bhitaha", "Madhubani")),
                BiharSubDivision("Narkatiaganj (नरकटियागंज)", listOf("Narkatiaganj", "Lauriya", "Mainatand", "Sikta", "Gaunaha"))
            )
        ),
        BiharDistrict(
            id = "siwan",
            nameEn = "Siwan",
            nameHi = "सीवान",
            subDivisions = listOf(
                BiharSubDivision("Siwan Sadar (सीवान सदर)", listOf("Siwan", "Barharia", "Mairwa", "Guthani", "Darauli", "Ziradei", "Andar")),
                BiharSubDivision("Maharajganj (महाराजगंज)", listOf("Maharajganj", "Daraundha", "Goreakothi", "Basantpur", "Bhagwanpur"))
            )
        ),
        BiharDistrict(
            id = "madhubani",
            nameEn = "Madhubani",
            nameHi = "मधुबनी",
            subDivisions = listOf(
                BiharSubDivision("Madhubani Sadar (मधुबनी सदर)", listOf("Rajnagar", "Kaluahi", "Pandaul", "Rahika", "Bisfi")),
                BiharSubDivision("Benipatti (बेनीपट्टी)", listOf("Benipatti", "Madhwapur", "Harlakhi", "Basopatti")),
                BiharSubDivision("Jhanjharpur (झंझारपुर)", listOf("Jhanjharpur", "Lakhnaur", "Madhepur", "Andhrathari")),
                BiharSubDivision("Jainagar (जयनगर)", listOf("Jainagar", "Ladania", "Khajauli", "Babubarhi")),
                BiharSubDivision("Phulparas (फुलपरास)", listOf("Phulparas", "Ghoghardiha", "Laukaha", "Laukahi"))
            )
        )
    )

    fun getAllDistrictNamesEn(): List<String> = districts.map { it.nameEn }
    fun getDistrictByName(name: String): BiharDistrict? = districts.find {
        it.nameEn.equals(name, ignoreCase = true) || it.nameHi.equals(name, ignoreCase = true)
    } ?: districts.firstOrNull()
}

package com.nuranatak.weatherapp.data.model

data class Country(
    val code: String,
    val name: String
)

data class City(
    val name: String,
    val countryCode: String
)

object CountryCityData {
    val countries = listOf(
        // Europe
        Country("AD", "Andorra"),
        Country("AL", "Albania"),
        Country("AT", "Austria"),
        Country("BA", "Bosnia and Herzegovina"),
        Country("BE", "Belgium"),
        Country("BG", "Bulgaria"),
        Country("BY", "Belarus"),
        Country("CH", "Switzerland"),
        Country("CY", "Cyprus"),
        Country("CZ", "Czech Republic"),
        Country("DE", "Germany"),
        Country("DK", "Denmark"),
        Country("EE", "Estonia"),
        Country("ES", "Spain"),
        Country("FI", "Finland"),
        Country("FR", "France"),
        Country("GB", "United Kingdom"),
        Country("GE", "Georgia"),
        Country("GR", "Greece"),
        Country("HR", "Croatia"),
        Country("HU", "Hungary"),
        Country("IE", "Ireland"),
        Country("IS", "Iceland"),
        Country("IT", "Italy"),
        Country("LI", "Liechtenstein"),
        Country("LT", "Lithuania"),
        Country("LU", "Luxembourg"),
        Country("LV", "Latvia"),
        Country("MC", "Monaco"),
        Country("MD", "Moldova"),
        Country("ME", "Montenegro"),
        Country("MK", "North Macedonia"),
        Country("MT", "Malta"),
        Country("NL", "Netherlands"),
        Country("NO", "Norway"),
        Country("PL", "Poland"),
        Country("PT", "Portugal"),
        Country("RO", "Romania"),
        Country("RS", "Serbia"),
        Country("RU", "Russia"),
        Country("SE", "Sweden"),
        Country("SI", "Slovenia"),
        Country("SK", "Slovakia"),
        Country("SM", "San Marino"),
        Country("TR", "Turkey"),
        Country("UA", "Ukraine"),
        Country("VA", "Vatican City"),
        
        // Asia
        Country("AF", "Afghanistan"),
        Country("AM", "Armenia"),
        Country("AZ", "Azerbaijan"),
        Country("BD", "Bangladesh"),
        Country("BH", "Bahrain"),
        Country("BN", "Brunei"),
        Country("BT", "Bhutan"),
        Country("CN", "China"),
        Country("GE", "Georgia"),
        Country("HK", "Hong Kong"),
        Country("ID", "Indonesia"),
        Country("IL", "Israel"),
        Country("IN", "India"),
        Country("IQ", "Iraq"),
        Country("IR", "Iran"),
        Country("JO", "Jordan"),
        Country("JP", "Japan"),
        Country("KG", "Kyrgyzstan"),
        Country("KH", "Cambodia"),
        Country("KP", "North Korea"),
        Country("KR", "South Korea"),
        Country("KW", "Kuwait"),
        Country("KZ", "Kazakhstan"),
        Country("LA", "Laos"),
        Country("LB", "Lebanon"),
        Country("LK", "Sri Lanka"),
        Country("MM", "Myanmar"),
        Country("MN", "Mongolia"),
        Country("MO", "Macau"),
        Country("MV", "Maldives"),
        Country("MY", "Malaysia"),
        Country("NP", "Nepal"),
        Country("OM", "Oman"),
        Country("PH", "Philippines"),
        Country("PK", "Pakistan"),
        Country("PS", "Palestine"),
        Country("QA", "Qatar"),
        Country("SA", "Saudi Arabia"),
        Country("SG", "Singapore"),
        Country("SY", "Syria"),
        Country("TH", "Thailand"),
        Country("TJ", "Tajikistan"),
        Country("TL", "East Timor"),
        Country("TM", "Turkmenistan"),
        Country("TW", "Taiwan"),
        Country("UZ", "Uzbekistan"),
        Country("VN", "Vietnam"),
        Country("YE", "Yemen"),
        
        // Africa
        Country("AO", "Angola"),
        Country("BF", "Burkina Faso"),
        Country("BI", "Burundi"),
        Country("BJ", "Benin"),
        Country("BW", "Botswana"),
        Country("CD", "Democratic Republic of the Congo"),
        Country("CF", "Central African Republic"),
        Country("CG", "Republic of the Congo"),
        Country("CI", "Ivory Coast"),
        Country("CM", "Cameroon"),
        Country("CV", "Cape Verde"),
        Country("DJ", "Djibouti"),
        Country("DZ", "Algeria"),
        Country("EG", "Egypt"),
        Country("EH", "Western Sahara"),
        Country("ER", "Eritrea"),
        Country("ET", "Ethiopia"),
        Country("GA", "Gabon"),
        Country("GH", "Ghana"),
        Country("GM", "Gambia"),
        Country("GN", "Guinea"),
        Country("GQ", "Equatorial Guinea"),
        Country("GW", "Guinea-Bissau"),
        Country("KE", "Kenya"),
        Country("KM", "Comoros"),
        Country("LR", "Liberia"),
        Country("LS", "Lesotho"),
        Country("LY", "Libya"),
        Country("MA", "Morocco"),
        Country("MG", "Madagascar"),
        Country("ML", "Mali"),
        Country("MR", "Mauritania"),
        Country("MU", "Mauritius"),
        Country("MW", "Malawi"),
        Country("MZ", "Mozambique"),
        Country("NA", "Namibia"),
        Country("NE", "Niger"),
        Country("NG", "Nigeria"),
        Country("RW", "Rwanda"),
        Country("SC", "Seychelles"),
        Country("SD", "Sudan"),
        Country("SL", "Sierra Leone"),
        Country("SN", "Senegal"),
        Country("SO", "Somalia"),
        Country("SS", "South Sudan"),
        Country("ST", "São Tomé and Príncipe"),
        Country("SZ", "Eswatini"),
        Country("TD", "Chad"),
        Country("TG", "Togo"),
        Country("TN", "Tunisia"),
        Country("TZ", "Tanzania"),
        Country("UG", "Uganda"),
        Country("ZA", "South Africa"),
        Country("ZM", "Zambia"),
        Country("ZW", "Zimbabwe"),
        
        // North America
        Country("AG", "Antigua and Barbuda"),
        Country("BB", "Barbados"),
        Country("BZ", "Belize"),
        Country("CA", "Canada"),
        Country("CR", "Costa Rica"),
        Country("CU", "Cuba"),
        Country("DM", "Dominica"),
        Country("DO", "Dominican Republic"),
        Country("GD", "Grenada"),
        Country("GT", "Guatemala"),
        Country("HN", "Honduras"),
        Country("HT", "Haiti"),
        Country("JM", "Jamaica"),
        Country("KN", "Saint Kitts and Nevis"),
        Country("LC", "Saint Lucia"),
        Country("MX", "Mexico"),
        Country("NI", "Nicaragua"),
        Country("PA", "Panama"),
        Country("SV", "El Salvador"),
        Country("TT", "Trinidad and Tobago"),
        Country("US", "United States"),
        Country("VC", "Saint Vincent and the Grenadines"),
        
        // South America
        Country("AR", "Argentina"),
        Country("BO", "Bolivia"),
        Country("BR", "Brazil"),
        Country("CL", "Chile"),
        Country("CO", "Colombia"),
        Country("EC", "Ecuador"),
        Country("FK", "Falkland Islands"),
        Country("GF", "French Guiana"),
        Country("GY", "Guyana"),
        Country("PE", "Peru"),
        Country("PY", "Paraguay"),
        Country("SR", "Suriname"),
        Country("UY", "Uruguay"),
        Country("VE", "Venezuela"),
        
        // Oceania
        Country("AS", "American Samoa"),
        Country("AU", "Australia"),
        Country("CK", "Cook Islands"),
        Country("FJ", "Fiji"),
        Country("FM", "Micronesia"),
        Country("GU", "Guam"),
        Country("KI", "Kiribati"),
        Country("MH", "Marshall Islands"),
        Country("MP", "Northern Mariana Islands"),
        Country("NC", "New Caledonia"),
        Country("NF", "Norfolk Island"),
        Country("NR", "Nauru"),
        Country("NU", "Niue"),
        Country("NZ", "New Zealand"),
        Country("PF", "French Polynesia"),
        Country("PG", "Papua New Guinea"),
        Country("PN", "Pitcairn Islands"),
        Country("PW", "Palau"),
        Country("SB", "Solomon Islands"),
        Country("TK", "Tokelau"),
        Country("TO", "Tonga"),
        Country("TV", "Tuvalu"),
        Country("VU", "Vanuatu"),
        Country("WF", "Wallis and Futuna"),
        Country("WS", "Samoa")
    ).sortedBy { it.name }

    val cities = listOf(
        // Turkey - All 81 Provinces
        City("Adana", "TR"),
        City("Adıyaman", "TR"),
        City("Afyonkarahisar", "TR"),
        City("Ağrı", "TR"),
        City("Amasya", "TR"),
        City("Ankara", "TR"),
        City("Antalya", "TR"),
        City("Artvin", "TR"),
        City("Aydın", "TR"),
        City("Balıkesir", "TR"),
        City("Bilecik", "TR"),
        City("Bingöl", "TR"),
        City("Bitlis", "TR"),
        City("Bolu", "TR"),
        City("Burdur", "TR"),
        City("Bursa", "TR"),
        City("Çanakkale", "TR"),
        City("Çankırı", "TR"),
        City("Çorum", "TR"),
        City("Denizli", "TR"),
        City("Diyarbakır", "TR"),
        City("Edirne", "TR"),
        City("Elazığ", "TR"),
        City("Erzincan", "TR"),
        City("Erzurum", "TR"),
        City("Eskişehir", "TR"),
        City("Gaziantep", "TR"),
        City("Giresun", "TR"),
        City("Gümüşhane", "TR"),
        City("Hakkâri", "TR"),
        City("Hatay", "TR"),
        City("Isparta", "TR"),
        City("Mersin", "TR"),
        City("Istanbul", "TR"),
        City("İzmir", "TR"),
        City("Kars", "TR"),
        City("Kastamonu", "TR"),
        City("Kayseri", "TR"),
        City("Kırklareli", "TR"),
        City("Kırşehir", "TR"),
        City("Kocaeli", "TR"),
        City("Konya", "TR"),
        City("Kütahya", "TR"),
        City("Malatya", "TR"),
        City("Manisa", "TR"),
        City("Kahramanmaraş", "TR"),
        City("Mardin", "TR"),
        City("Muğla", "TR"),
        City("Muş", "TR"),
        City("Nevşehir", "TR"),
        City("Niğde", "TR"),
        City("Ordu", "TR"),
        City("Rize", "TR"),
        City("Sakarya", "TR"),
        City("Samsun", "TR"),
        City("Siirt", "TR"),
        City("Sinop", "TR"),
        City("Sivas", "TR"),
        City("Tekirdağ", "TR"),
        City("Tokat", "TR"),
        City("Trabzon", "TR"),
        City("Tunceli", "TR"),
        City("Şanlıurfa", "TR"),
        City("Uşak", "TR"),
        City("Van", "TR"),
        City("Yozgat", "TR"),
        City("Zonguldak", "TR"),
        City("Aksaray", "TR"),
        City("Bayburt", "TR"),
        City("Karaman", "TR"),
        City("Kırıkkale", "TR"),
        City("Batman", "TR"),
        City("Şırnak", "TR"),
        City("Bartın", "TR"),
        City("Ardahan", "TR"),
        City("Iğdır", "TR"),
        City("Yalova", "TR"),
        City("Karabük", "TR"),
        City("Kilis", "TR"),
        City("Osmaniye", "TR"),
        City("Düzce", "TR"),
        
        // United States
        City("New York", "US"),
        City("Los Angeles", "US"),
        City("Chicago", "US"),
        City("Houston", "US"),
        City("Phoenix", "US"),
        City("Philadelphia", "US"),
        City("San Antonio", "US"),
        City("San Diego", "US"),
        City("Dallas", "US"),
        City("San Jose", "US"),
        
        // United Kingdom
        City("London", "GB"),
        City("Birmingham", "GB"),
        City("Manchester", "GB"),
        City("Glasgow", "GB"),
        City("Liverpool", "GB"),
        City("Leeds", "GB"),
        City("Sheffield", "GB"),
        City("Edinburgh", "GB"),
        City("Bristol", "GB"),
        City("Cardiff", "GB"),
        
        // Germany
        City("Berlin", "DE"),
        City("Hamburg", "DE"),
        City("Munich", "DE"),
        City("Cologne", "DE"),
        City("Frankfurt", "DE"),
        City("Stuttgart", "DE"),
        City("Düsseldorf", "DE"),
        City("Dortmund", "DE"),
        City("Essen", "DE"),
        City("Leipzig", "DE"),
        
        // France
        City("Paris", "FR"),
        City("Marseille", "FR"),
        City("Lyon", "FR"),
        City("Toulouse", "FR"),
        City("Nice", "FR"),
        City("Nantes", "FR"),
        City("Strasbourg", "FR"),
        City("Montpellier", "FR"),
        City("Bordeaux", "FR"),
        City("Lille", "FR"),
        
        // Italy
        City("Rome", "IT"),
        City("Milan", "IT"),
        City("Naples", "IT"),
        City("Turin", "IT"),
        City("Palermo", "IT"),
        City("Genoa", "IT"),
        City("Bologna", "IT"),
        City("Florence", "IT"),
        City("Bari", "IT"),
        City("Catania", "IT"),
        
        // Spain
        City("Madrid", "ES"),
        City("Barcelona", "ES"),
        City("Valencia", "ES"),
        City("Seville", "ES"),
        City("Zaragoza", "ES"),
        City("Málaga", "ES"),
        City("Murcia", "ES"),
        City("Palma", "ES"),
        City("Las Palmas", "ES"),
        City("Bilbao", "ES"),
        
        // Netherlands
        City("Amsterdam", "NL"),
        City("Rotterdam", "NL"),
        City("The Hague", "NL"),
        City("Utrecht", "NL"),
        City("Eindhoven", "NL"),
        City("Tilburg", "NL"),
        City("Groningen", "NL"),
        City("Almere", "NL"),
        City("Breda", "NL"),
        City("Nijmegen", "NL"),
        
        // Belgium
        City("Brussels", "BE"),
        City("Antwerp", "BE"),
        City("Ghent", "BE"),
        City("Charleroi", "BE"),
        City("Liège", "BE"),
        City("Bruges", "BE"),
        City("Namur", "BE"),
        City("Leuven", "BE"),
        City("Mons", "BE"),
        City("Aalst", "BE"),
        
        // Switzerland
        City("Zurich", "CH"),
        City("Geneva", "CH"),
        City("Basel", "CH"),
        City("Bern", "CH"),
        City("Lausanne", "CH"),
        City("Winterthur", "CH"),
        City("Lucerne", "CH"),
        City("St. Gallen", "CH"),
        City("Lugano", "CH"),
        City("Biel", "CH"),
        
        // Additional Major Cities
        City("Bangkok", "TH"),
        City("Ho Chi Minh City", "VN"),
        City("Jakarta", "ID"),
        City("Kuala Lumpur", "MY"),
        City("Singapore", "SG"),
        City("Manila", "PH"),
        City("Dhaka", "BD"),
        City("Karachi", "PK"),
        City("Tehran", "IR"),
        City("Riyadh", "SA"),
        City("Dubai", "AE"),
        City("Tel Aviv", "IL"),
        City("Amman", "JO"),
        City("Beirut", "LB"),
        City("Kuwait City", "KW"),
        City("Doha", "QA"),
        City("Manama", "BH"),
        City("Muscat", "OM"),
        City("Kabul", "AF"),
        City("Tashkent", "UZ"),
        City("Almaty", "KZ"),
        City("Ulaanbaatar", "MN"),
        City("Kathmandu", "NP"),
        City("Colombo", "LK"),
        City("Yangon", "MM"),
        City("Phnom Penh", "KH"),
        City("Vientiane", "LA"),
        City("Santiago", "CL"),
        City("Bogotá", "CO"),
        City("Lima", "PE"),
        City("Quito", "EC"),
        City("La Paz", "BO"),
        City("Asunción", "PY"),
        City("Montevideo", "UY"),
        City("Caracas", "VE"),
        City("Havana", "CU"),
        City("Kingston", "JM"),
        City("Port-au-Prince", "HT"),
        City("Santo Domingo", "DO"),
        City("San José", "CR"),
        City("Panama City", "PA"),
        City("Guatemala City", "GT"),
        City("Tegucigalpa", "HN"),
        City("San Salvador", "SV"),
        City("Managua", "NI"),
        City("Belize City", "BZ"),
        City("Nassau", "BS"),
        City("Bridgetown", "BB"),
        City("Port of Spain", "TT"),
        City("Reykjavik", "IS"),
        City("Luxembourg City", "LU"),
        City("Valletta", "MT"),
        City("Nicosia", "CY"),
        City("Andorra la Vella", "AD"),
        City("Monaco", "MC"),
        City("Tirana", "AL"),
        City("Sarajevo", "BA"),
        City("Podgorica", "ME"),
        City("Skopje", "MK"),
        City("Belgrade", "RS"),
        City("Zagreb", "HR"),
        City("Ljubljana", "SI"),
        City("Bratislava", "SK"),
        City("Vilnius", "LT"),
        City("Riga", "LV"),
        City("Tallinn", "EE"),
        City("Minsk", "BY"),
        City("Chișinău", "MD"),
        City("Yerevan", "AM"),
        City("Baku", "AZ"),
        City("Tbilisi", "GE"),
        City("Taipei", "TW"),
        City("Hong Kong", "HK"),
        City("Suva", "FJ"),
        City("Port Moresby", "PG"),
        City("Auckland", "NZ"),
        
        // Additional Major World Cities
        City("Tokyo", "JP"),
        City("Osaka", "JP"),
        City("Kyoto", "JP"),
        City("Beijing", "CN"),
        City("Shanghai", "CN"),
        City("Guangzhou", "CN"),
        City("Mumbai", "IN"),
        City("Delhi", "IN"),
        City("Bangalore", "IN"),
        City("São Paulo", "BR"),
        City("Rio de Janeiro", "BR"),
        City("Brasília", "BR"),
        City("Moscow", "RU"),
        City("Saint Petersburg", "RU"),
        City("Novosibirsk", "RU"),
        City("Mexico City", "MX"),
        City("Guadalajara", "MX"),
        City("Monterrey", "MX"),
        City("Seoul", "KR"),
        City("Busan", "KR"),
        City("Incheon", "KR"),
        City("Cairo", "EG"),
        City("Alexandria", "EG"),
        City("Giza", "EG"),
        City("Lagos", "NG"),
        City("Kano", "NG"),
        City("Ibadan", "NG"),
        City("Johannesburg", "ZA"),
        City("Cape Town", "ZA"),
        City("Durban", "ZA"),
        City("Warsaw", "PL"),
        City("Kraków", "PL"),
        City("Łódź", "PL"),
        City("Stockholm", "SE"),
        City("Gothenburg", "SE"),
        City("Oslo", "NO"),
        City("Bergen", "NO"),
        City("Copenhagen", "DK"),
        City("Aarhus", "DK"),
        City("Helsinki", "FI"),
        City("Tampere", "FI"),
        City("Budapest", "HU"),
        City("Prague", "CZ"),
        City("Bucharest", "RO"),
        City("Sofia", "BG"),
        City("Vienna", "AT"),
        City("Salzburg", "AT"),
        City("Toronto", "CA"),
        City("Montreal", "CA"),
        City("Vancouver", "CA"),
        City("Melbourne", "AU"),
        City("Brisbane", "AU"),
        City("Perth", "AU"),
        City("Chiang Mai", "TH"),
        City("Phuket", "TH"),
        City("Hanoi", "VN"),
        City("Da Nang", "VN"),
        City("Surabaya", "ID"),
        City("Bandung", "ID"),
        City("George Town", "MY"),
        City("Johor Bahru", "MY"),
        City("Cebu City", "PH"),
        City("Davao City", "PH"),
        City("Jerusalem", "IL"),
        City("Haifa", "IL"),
        City("Jeddah", "SA"),
        City("Mecca", "SA"),
        City("Abu Dhabi", "AE"),
        City("Sharjah", "AE"),
        City("Casablanca", "MA"),
        City("Rabat", "MA"),
        City("Tunis", "TN"),
        City("Oran", "DZ"),
        City("Addis Ababa", "ET"),
        City("Nairobi", "KE"),
        City("Dar es Salaam", "TZ"),
        City("Kampala", "UG"),
        City("Accra", "GH"),
        City("Buenos Aires", "AR"),
        City("Córdoba", "AR"),
        City("Valparaíso", "CL"),
        City("Medellín", "CO"),
        City("Guayaquil", "EC"),
        City("Arequipa", "PE"),
        
        // Missing Cities for Countries Without Any Cities
        
        // Liechtenstein
        City("Vaduz", "LI"),
        City("Schaan", "LI"),
        City("Triesen", "LI"),
        
        // San Marino
        City("San Marino", "SM"),
        City("Serravalle", "SM"),
        City("Borgo Maggiore", "SM"),
        
        // Vatican City
        City("Vatican City", "VA"),
        
        // Additional Missing Countries
        
        // Brunei
        City("Bandar Seri Begawan", "BN"),
        City("Kuala Belait", "BN"),
        City("Seria", "BN"),
        
        // Bhutan
        City("Thimphu", "BT"),
        City("Phuntsholing", "BT"),
        City("Paro", "BT"),
        
        // North Korea
        City("Pyongyang", "KP"),
        City("Hamhung", "KP"),
        City("Chongjin", "KP"),
        
        // Kyrgyzstan
        City("Bishkek", "KG"),
        City("Osh", "KG"),
        City("Jalal-Abad", "KG"),
        
        // Tajikistan
        City("Dushanbe", "TJ"),
        City("Khujand", "TJ"),
        City("Kulob", "TJ"),
        
        // Turkmenistan
        City("Ashgabat", "TM"),
        City("Türkmenabat", "TM"),
        City("Daşoguz", "TM"),
        
        // Macau
        City("Macau", "MO"),
        
        // Maldives
        City("Malé", "MV"),
        City("Addu City", "MV"),
        City("Fuvahmulah", "MV"),
        
        // East Timor
        City("Dili", "TL"),
        City("Baucau", "TL"),
        City("Maliana", "TL"),
        
        // Palestine
        City("Ramallah", "PS"),
        City("Gaza", "PS"),
        City("Hebron", "PS"),
        
        // Syria
        City("Damascus", "SY"),
        City("Aleppo", "SY"),
        City("Homs", "SY"),
        
        // Yemen
        City("Sana'a", "YE"),
        City("Aden", "YE"),
        City("Taiz", "YE"),
        
        // Additional African Countries
        
        // Burundi
        City("Bujumbura", "BI"),
        City("Gitega", "BI"),
        City("Muyinga", "BI"),
        
        // Benin
        City("Porto-Novo", "BJ"),
        City("Cotonou", "BJ"),
        City("Parakou", "BJ"),
        
        // Western Sahara
        City("Laayoune", "EH"),
        City("Dakhla", "EH"),
        City("Smara", "EH"),
        
        // Mauritania
        City("Nouakchott", "MR"),
        City("Nouadhibou", "MR"),
        City("Kaédi", "MR"),
        
        // Mozambique
        City("Maputo", "MZ"),
        City("Matola", "MZ"),
        City("Beira", "MZ"),
        
        // Rwanda
        City("Kigali", "RW"),
        City("Butare", "RW"),
        City("Gitarama", "RW"),
        
        // Togo
        City("Lomé", "TG"),
        City("Sokodé", "TG"),
        City("Kara", "TG"),
        
        // Additional North American Countries
        
        // Antigua and Barbuda
        City("Saint John's", "AG"),
        City("All Saints", "AG"),
        City("Liberta", "AG"),
        
        // Dominica
        City("Roseau", "DM"),
        City("Portsmouth", "DM"),
        City("Marigot", "DM"),
        
        // Grenada
        City("Saint George's", "GD"),
        City("Gouyave", "GD"),
        City("Grenville", "GD"),
        
        // Saint Kitts and Nevis
        City("Basseterre", "KN"),
        City("Charlestown", "KN"),
        City("Sandy Point Town", "KN"),
        
        // Saint Lucia
        City("Castries", "LC"),
        City("Vieux Fort", "LC"),
        City("Soufrière", "LC"),
        
        // Saint Vincent and the Grenadines
        City("Kingstown", "VC"),
        City("Georgetown", "VC"),
        City("Byera Village", "VC"),
        
        // Additional South American Countries
        
        // Falkland Islands
        City("Stanley", "FK"),
        City("Goose Green", "FK"),
        City("Port Howard", "FK"),
        
        // French Guiana
        City("Cayenne", "GF"),
        City("Saint-Laurent-du-Maroni", "GF"),
        City("Kourou", "GF"),
        
        // Guyana
        City("Georgetown", "GY"),
        City("Linden", "GY"),
        City("New Amsterdam", "GY"),
        
        // Suriname
        City("Paramaribo", "SR"),
        City("Lelydorp", "SR"),
        City("Nieuw Nickerie", "SR"),
        
        // Additional Oceania Countries
        
        // American Samoa
        City("Pago Pago", "AS"),
        City("Tafuna", "AS"),
        City("Leone", "AS"),
        
        // Cook Islands
        City("Avarua", "CK"),
        City("Arutanga", "CK"),
        City("Omoka", "CK"),
        
        // Micronesia
        City("Palikir", "FM"),
        City("Weno", "FM"),
        City("Colonia", "FM"),
        
        // Guam
        City("Hagåtña", "GU"),
        City("Dededo", "GU"),
        City("Tamuning", "GU"),
        
        // Kiribati
        City("Tarawa", "KI"),
        City("Bairiki", "KI"),
        City("Betio", "KI"),
        
        // Marshall Islands
        City("Majuro", "MH"),
        City("Ebeye", "MH"),
        City("Jaluit", "MH"),
        
        // Northern Mariana Islands
        City("Saipan", "MP"),
        City("Garapan", "MP"),
        City("San Jose", "MP"),
        
        // New Caledonia
        City("Nouméa", "NC"),
        City("Mont-Dore", "NC"),
        City("Dumbéa", "NC"),
        
        // Norfolk Island
        City("Kingston", "NF"),
        City("Burnt Pine", "NF"),
        City("Cascade", "NF"),
        
        // Nauru
        City("Yaren", "NR"),
        City("Denigomodu", "NR"),
        City("Meneng", "NR"),
        
        // Niue
        City("Alofi", "NU"),
        City("Hakupu", "NU"),
        City("Avatele", "NU"),
        
        // French Polynesia
        City("Papeete", "PF"),
        City("Faaa", "PF"),
        City("Punaauia", "PF"),
        
        // Pitcairn Islands
        City("Adamstown", "PN"),
        
        // Palau
        City("Ngerulmud", "PW"),
        City("Koror", "PW"),
        City("Airai", "PW"),
        
        // Solomon Islands
        City("Honiara", "SB"),
        City("Auki", "SB"),
        City("Gizo", "SB"),
        
        // Tokelau
        City("Fakaofo", "TK"),
        City("Nukunonu", "TK"),
        City("Atafu", "TK"),
        
        // Tonga
        City("Nuku'alofa", "TO"),
        City("Neiafu", "TO"),
        City("Pangai", "TO"),
        
        // Tuvalu
        City("Funafuti", "TV"),
        City("Nanumanga", "TV"),
        City("Nanumea", "TV"),
        
        // Vanuatu
        City("Port Vila", "VU"),
        City("Luganville", "VU"),
        City("Norsup", "VU"),
        
        // Wallis and Futuna
        City("Mata-Utu", "WF"),
        City("Leava", "WF"),
        City("Alo", "WF"),
        
        // Samoa
        City("Apia", "WS"),
        City("Vaitele", "WS"),
        City("Faleula", "WS")
    ).sortedBy { it.name }

    fun getCitiesByCountry(countryCode: String): List<City> {
        return cities.filter { it.countryCode == countryCode }
    }
}

package com.example.data

object VocabSeedSet1A {
    val words: List<VocabWord> = listOf(
        VocabWord(
            id = 1,
            setNumber = 1,
            word = "Hilarious",
            bengaliPronunciation = "হিলেয়ারিয়াস",
            ipa = "/hɪˈleə.ri.əs/",
            bengaliMeanings = "অত্যন্ত হাস্যকর, প্রচণ্ড মজাদার, হাসিয়ে পেটে খিল ধরানোর মতো",
            englishDefinition = "Extremely funny and causing a lot of laughter.",
            bengaliExplanation = "কোনো ঘটনা, গল্প, সিনেমা বা কথা যখন এতটাই মজার হয় যে মানুষ হাসি থামাতে পারে না, তখন তাকে 'Hilarious' বলা হয়। এটি সাধারণ 'funny' শব্দের চেয়ে অনেক বেশি জোরালো।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "hilarious",
            exampleSentence1 = "The comedian told a hilarious story that made the entire audience roar with laughter.",
            exampleTranslation1 = "কৌতুক অভিনেতা এমন একটি অত্যন্ত হাস্যকর গল্প বললেন যে পুরো দর্শকসারি হাসিতে ফেটে পড়ল।",
            exampleSentence2 = "We watched a hilarious movie last night and laughed until our stomachs hurt.",
            exampleTranslation2 = "গত রাতে আমরা একটি ভীষণ মজার সিনেমা দেখেছি এবং পেটে ব্যথা হওয়া পর্যন্ত হেসেছি।",
            synonyms = listOf(
                RelatedWord("Amusing", "অ্যামিউজিং", "/əˈmjuː.zɪŋ/", "মজাদার / হাস্যকর"),
                RelatedWord("Comical", "কমিক্যাল", "/ˈkɒm.ɪ.kəl/", "কৌতুকপূর্ণ"),
                RelatedWord("Humorous", "হিউমারাস", "/ˈhjuː.mə.rəs/", "রসিকতাপূর্ণ"),
                RelatedWord("Uproarious", "আপরোরিয়াস", "/ʌpˈrɔː.ri.əs/", "প্রচণ্ড হাস্যকর")
            ),
            antonyms = listOf(
                RelatedWord("Solemn", "সলেম", "/ˈsɒl.əm/", "গম্ভীর / শান্ত"),
                RelatedWord("Tragic", "ট্র্যাজিক", "/ˈtrædʒ.ɪk/", "বিয়োগান্তক / মর্মান্তিক"),
                RelatedWord("Boring", "বোরিং", "/ˈbɔː.rɪŋ/", "বিরক্তিকর / একঘেয়ে")
            )
        ),
        VocabWord(
            id = 2,
            setNumber = 1,
            word = "Generous",
            bengaliPronunciation = "জেনারাস",
            ipa = "/ˈdʒen.ər.əs/",
            bengaliMeanings = "উদার, দানশীল, মুক্তহস্ত, মহানুভব",
            englishDefinition = "Showing a readiness to give more of something, such as money or time, than is strictly necessary.",
            bengaliExplanation = "যিনি নিঃস্বার্থভাবে অন্যকে অর্থ, সময়, সাহায্য বা ভালোবাসা দিতে দ্বিধা করেন না, তাকে 'Generous' বলা হয়। কোনো পরিমাণের ক্ষেত্রেও 'যথেষ্ট বড়' অর্থে এটি ব্যবহৃত হয়।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "generous",
            exampleSentence1 = "It was very generous of you to pay for everyone's dinner.",
            exampleTranslation1 = "সবার রাতের খাবারের বিল পরিশোধ করাটা আপনার খুব উদারতার পরিচয় ছিল।",
            exampleSentence2 = "The charity received a generous donation from an anonymous businessperson.",
            exampleTranslation2 = "দাতব্য সংস্থাটি একজন অজ্ঞাতনামা ব্যবসায়ীর কাছ থেকে একটি বড় মাপের অনুদান পেয়েছে।",
            synonyms = listOf(
                RelatedWord("Charitable", "চ্যারিটেবল", "/ˈtʃær.ɪ.tə.bəl/", "দানশীল"),
                RelatedWord("Benevolent", "বেনেভোলেন্ট", "/bəˈnev.əl.ənt/", "পরোপকারী / দয়ালু"),
                RelatedWord("Magnanimous", "ম্যাগন্যানিমাস", "/mæɡˈnæn.ɪ.məs/", "মহানুভব"),
                RelatedWord("Liberal", "লিবারেল", "/ˈlɪb.ər.əl/", "উদার / মুক্তহস্ত")
            ),
            antonyms = listOf(
                RelatedWord("Selfish", "সেলফিশ", "/ˈsel.fɪʃ/", "স্বার্থপর"),
                RelatedWord("Stingy", "স্টিঞ্জি", "/ˈstɪn.dʒi/", "কৃপণ"),
                RelatedWord("Greedy", "গ্রিডি", "/ˈɡriː.di/", "লোভী")
            )
        ),
        VocabWord(
            id = 3,
            setNumber = 1,
            word = "Resilient",
            bengaliPronunciation = "রেজিলিয়েন্ট",
            ipa = "/rɪˈzɪl.jənt/",
            bengaliMeanings = "সহনশীল, দৃঢ়চেতা, ঘুরে দাঁড়াতে সক্ষম, স্থিতিস্থাপক",
            englishDefinition = "Able to withstand or recover quickly from difficult conditions.",
            bengaliExplanation = "কঠিন পরিস্থিতি, ব্যর্থতা বা বিপদের পরও যিনি দ্রুত মানসিকভাবে সামলে উঠে আবার স্বাভাবিক জীবনে ফিরতে পারেন, তাকে 'Resilient' বলা হয়।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.UPPER_INTERMEDIATE,
            imageKey = "resilient",
            exampleSentence1 = "Children are often more resilient than adults after a major change.",
            exampleTranslation1 = "বড় কোনো পরিবর্তনের পর শিশুরা প্রায়ই বড়দের চেয়ে দ্রুত সামলে নিতে পারে।",
            exampleSentence2 = "The local economy proved remarkably resilient despite the global recession.",
            exampleTranslation2 = "বৈশ্বিক মন্দা সত্ত্বেও স্থানীয় অর্থনীতি অসাধারণভাবে টিকে থাকার সক্ষমতা দেখিয়েছে।",
            synonyms = listOf(
                RelatedWord("Adaptable", "অ্যাডাপ্টেবল", "/əˈdæp.tə.bəl/", "মানিয়ে নিতে সক্ষম"),
                RelatedWord("Enduring", "এনডিউরিং", "/ɪnˈdjʊə.rɪŋ/", "স্থায়ী / সহনশীল"),
                RelatedWord("Tenacious", "টেনেশাস", "/təˈneɪ.ʃəs/", "অধ্যবসায়ী / দৃঢ়সংকল্প")
            ),
            antonyms = listOf(
                RelatedWord("Fragile", "ফ্র্যাজাইল", "/ˈfrædʒ.aɪl/", "ভঙ্গুর / নাজুক"),
                RelatedWord("Vulnerable", "ভালনারেবল", "/ˈvʌl.nər.ə.bəl/", "অরক্ষিত / দুর্বল")
            )
        ),
        VocabWord(
            id = 4,
            setNumber = 1,
            word = "Authentic",
            bengaliPronunciation = "অথেনটিক",
            ipa = "/ɔːˈθen.tɪk/",
            bengaliMeanings = "খাঁটি, আসল, নির্ভরযোগ্য, প্রামাণিক",
            englishDefinition = "Genuine, real, and true to its stated origin or nature.",
            bengaliExplanation = "যেটি নকল নয়, পুরোপুরি আসল বা বিশ্বস্ত উৎস থেকে এসেছে—তাকে 'Authentic' বলা হয়। খাবার, শিল্পকর্ম, অভিজ্ঞতা বা মানুষের আচরণ বোঝাতে এটি দারুণভাবে মানানসই।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "generous",
            exampleSentence1 = "The museum displays authentic manuscripts from the seventeenth century.",
            exampleTranslation1 = "জাদুঘরটিতে সপ্তদশ শতাব্দীর আসল পাণ্ডুলিপি প্রদর্শিত হচ্ছে।",
            exampleSentence2 = "We visited a small café known for its authentic Bengali sweets.",
            exampleTranslation2 = "আমরা একটি ছোট ক্যাফেতে গিয়েছিলাম যা খাঁটি বাংলা মিষ্টির জন্য পরিচিত।",
            synonyms = listOf(
                RelatedWord("Genuine", "জেনুইন", "/ˈdʒen.ju.ɪn/", "আসল / খাঁটি"),
                RelatedWord("Original", "অরিজিনাল", "/əˈrɪdʒ.ə.nəl/", "মৌলিক / আসল"),
                RelatedWord("Credible", "ক্রেডিবল", "/ˈkred.ə.bəl/", "বিশ্বাসযোগ্য")
            ),
            antonyms = listOf(
                RelatedWord("Counterfeit", "কাউন্টারফিট", "/ˈkaʊn.tə.fɪt/", "নকল / জাল"),
                RelatedWord("Artificial", "আর্টিফিশিয়াল", "/ˌɑː.tɪˈfɪʃ.əl/", "কৃত্রিম"),
                RelatedWord("Fabricated", "ফ্যাব্রিকেটেড", "/ˈfæb.rɪ.keɪ.tɪd/", "বানানো / মিথ্যা")
            )
        ),
        VocabWord(
            id = 5,
            setNumber = 1,
            word = "Curiosity",
            bengaliPronunciation = "কিউরিঅসিটি",
            ipa = "/ˌkjʊə.riˈɒs.ə.ti/",
            bengaliMeanings = "কৌতূহল, জানার আগ্রহ, অনুসন্ধিৎসা",
            englishDefinition = "A strong desire to know or learn something.",
            bengaliExplanation = "নতুন কিছু জানা, বোঝা বা আবিষ্কার করার প্রবল ইচ্ছাকেই 'Curiosity' বলে। বিজ্ঞান, পড়াশোনা ও সৃজনশীল চিন্তার পেছনে এটিই সবচেয়ে বড় চালিকাশক্তি।",
            partOfSpeech = "Noun",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "hero",
            exampleSentence1 = "Her natural curiosity led her to explore ancient languages.",
            exampleTranslation1 = "তার স্বাভাবিক কৌতূহল তাকে প্রাচীন ভাষাগুলো নিয়ে জানতে উদ্বুদ্ধ করেছিল।",
            exampleSentence2 = "I opened the mysterious envelope purely out of curiosity.",
            exampleTranslation2 = "আমি কেবল কৌতূহলের বশেই রহস্যময় খামটি খুলেছিলাম।",
            synonyms = listOf(
                RelatedWord("Inquisitiveness", "ইনকুইজিটিভনেস", "/ɪnˈkwɪz.ə.tɪv.nəs/", "জিজ্ঞাসু মনোভাব"),
                RelatedWord("Interest", "ইন্টারেস্ট", "/ˈɪn.trəst/", "আগ্রহ"),
                RelatedWord("Wonder", "ওয়ান্ডার", "/ˈwʌn.dər/", "বিস্ময় / জানার আকাঙ্ক্ষা")
            ),
            antonyms = listOf(
                RelatedWord("Apathy", "অ্যাপাথি", "/ˈæp.ə.θi/", "উদাসীনতা"),
                RelatedWord("Indifference", "ইনডিফারেন্স", "/ɪnˈdɪf.ər.əns/", "অনীহা / অনাগ্রহ")
            )
        ),
        VocabWord(
            id = 6,
            setNumber = 1,
            word = "Diligent",
            bengaliPronunciation = "ডিলিজেন্ট",
            ipa = "/ˈdɪl.ɪ.dʒənt/",
            bengaliMeanings = "পরিশ্রমী, মনোযোগী, নিষ্ঠাবান",
            englishDefinition = "Having or showing care and conscientiousness in one's work or duties.",
            bengaliExplanation = "যিনি কোনো কাজ অত্যন্ত যত্ন, ধৈর্য ও নিয়মিত পরিশ্রমের সাথে করেন, তাকে 'Diligent' বলা হয়। এটি শুধু ব্যস্ত থাকা নয়, বরং নিষ্ঠার সাথে কাজ সম্পন্ন করা বোঝায়।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "resilient",
            exampleSentence1 = "After months of diligent preparation, Rafi passed the medical exam with top marks.",
            exampleTranslation1 = "কয়েক মাসের নিষ্ঠাবান প্রস্তুতির পর রাফি সর্বোচ্চ নম্বর পেয়ে মেডিকেল পরীক্ষায় উত্তীর্ণ হয়েছে।",
            exampleSentence2 = "A diligent researcher always verifies every source before publishing.",
            exampleTranslation2 = "একজন পরিশ্রমী গবেষক প্রকাশের আগে প্রতিটি তথ্যসূত্র যাচাই করে নেন।",
            synonyms = listOf(
                RelatedWord("Industrious", "ইন্ডাস্ট্রিয়াস", "/ɪnˈdʌs.tri.əs/", "অত্যন্ত পরিশ্রমী"),
                RelatedWord("Attentive", "অ্যাটেনটিভ", "/əˈten.tɪv/", "মনোযোগী"),
                RelatedWord("Thorough", "থারো", "/ˈθʌr.ə/", "পুঙ্খানুপুঙ্খ / নিখুঁত")
            ),
            antonyms = listOf(
                RelatedWord("Negligent", "নেগলিজেন্ট", "/ˈneɡ.lɪ.dʒənt/", "অবহেলাকারী"),
                RelatedWord("Careless", "কেয়ারলেস", "/ˈkeə.ləs/", "অসতর্ক"),
                RelatedWord("Idle", "আইডল", "/ˈaɪ.dəl/", "অলস / নিষ্ক্রিয়")
            )
        ),
        VocabWord(
            id = 7,
            setNumber = 1,
            word = "Empathy",
            bengaliPronunciation = "এমপ্যাথি",
            ipa = "/ˈem.pə.θi/",
            bengaliMeanings = "সহমর্মিতা, অন্যের অনুভূতি বোঝার ক্ষমতা",
            englishDefinition = "The ability to understand and share the feelings of another person.",
            bengaliExplanation = "অন্য কারো জায়গায় নিজেকে কল্পনা করে তার দুঃখ, আনন্দ বা দুশ্চিন্তা গভীরভাবে অনুভব করার গুণকে 'Empathy' বলে। এটি শুধু করুণা ('sympathy') নয়, বরং আন্তরিক বোঝাপড়া।",
            partOfSpeech = "Noun",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "generous",
            exampleSentence1 = "Great leaders listen with genuine empathy when their team faces hardship.",
            exampleTranslation1 = "দল যখন কঠিন সময় পার করে, তখন মহান নেতারা আন্তরিক সহমর্মিতা নিয়ে শোনেন।",
            exampleSentence2 = "Reading literature often builds empathy for people from different backgrounds.",
            exampleTranslation2 = "সাহিত্য পাঠ প্রায়ই ভিন্ন পরিবেশের মানুষের প্রতি সহমর্মিতা গড়ে তোলে।",
            synonyms = listOf(
                RelatedWord("Compassion", "কম্প্যাশন", "/kəmˈpæʃ.ən/", "সমবেদনা / করুণা"),
                RelatedWord("Sensitivity", "সেন্সিটিভিটি", "/ˌsen.sɪˈtɪv.ə.ti/", "সংবেদনশীলতা"),
                RelatedWord("Understanding", "আন্ডারস্ট্যান্ডিং", "/ˌʌn.dəˈstæn.dɪŋ/", "বোঝাপড়া")
            ),
            antonyms = listOf(
                RelatedWord("Indifference", "ইনডিফারেন্স", "/ɪnˈdɪf.ər.əns/", "উদাসীনতা"),
                RelatedWord("Callousness", "ক্যালাসনেস", "/ˈkæl.əs.nəs/", "নির্মমতা / অনুভূতিহীনতা")
            )
        ),
        VocabWord(
            id = 8,
            setNumber = 1,
            word = "Reliable",
            bengaliPronunciation = "রিলায়েবল",
            ipa = "/rɪˈlaɪ.ə.bəl/",
            bengaliMeanings = "নির্ভরযোগ্য, বিশ্বাসযোগ্য, আস্থাভাজন",
            englishDefinition = "Consistently good in quality or performance; able to be trusted.",
            bengaliExplanation = "যে ব্যক্তি, তথ্য বা যন্ত্রের ওপর নিশ্চিন্তে ভরসা করা যায় এবং যা সবসময় প্রত্যাশা অনুযায়ী কাজ করে, তাকে 'Reliable' বলে।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "resilient",
            exampleSentence1 = "Anika is the most reliable colleague in our engineering team.",
            exampleTranslation1 = "অনিকা আমাদের ইঞ্জিনিয়ারিং দলের সবচেয়ে নির্ভরযোগ্য সহকর্মী।",
            exampleSentence2 = "Always confirm news with at least two reliable sources.",
            exampleTranslation2 = "সবসময় অন্তত দুটি নির্ভরযোগ্য সূত্র থেকে খবর নিশ্চিত করে নিন।",
            synonyms = listOf(
                RelatedWord("Dependable", "ডিপেন্ডেবল", "/dɪˈpen.də.bəl/", "ভরসাযোগ্য"),
                RelatedWord("Trustworthy", "ট্রাস্টওয়ার্দি", "/ˈtrʌstˌwɜː.ði/", "বিশ্বাসযোগ্য"),
                RelatedWord("Consistent", "কনসিস্টেন্ট", "/kənˈsɪs.tənt/", "ধারাবাহিক")
            ),
            antonyms = listOf(
                RelatedWord("Unreliable", "আনরিলায়েবল", "/ˌʌn.rɪˈlaɪ.ə.bəl/", "অনির্ভরযোগ্য"),
                RelatedWord("Erratic", "এর‍্যাটিক", "/ɪˈræt.ɪk/", "অস্থির / অনিয়মিত")
            )
        ),
        VocabWord(
            id = 9,
            setNumber = 1,
            word = "Vivid",
            bengaliPronunciation = "ভিভিড",
            ipa = "/ˈvɪv.ɪd/",
            bengaliMeanings = "উজ্জ্বল, প্রাণবন্ত, স্পষ্ট, জীবন্ত",
            englishDefinition = "Producing powerful feelings or strong, clear images in the mind.",
            bengaliExplanation = "কোনো রং, স্মৃতি, স্বপ্ন বা বর্ণনা যখন এতটাই স্পষ্ট ও প্রাণবন্ত হয় যে চোখের সামনে জীবন্ত হয়ে ভেসে ওঠে, তখন তাকে 'Vivid' বলা হয়।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "hilarious",
            exampleSentence1 = "I still have a vivid memory of watching the sunrise over Darjeeling.",
            exampleTranslation1 = "দার্জিলিংয়ে সূর্যোদয় দেখার একটি প্রাণবন্ত স্মৃতি আমার এখনো মনে আছে।",
            exampleSentence2 = "The artist painted the market scene in vivid shades of saffron and teal.",
            exampleTranslation2 = "শিল্পী বাজারের দৃশ্যটি উজ্জ্বল জাফরান ও ফিরোজা রঙে এঁকেছেন।",
            synonyms = listOf(
                RelatedWord("Vibrant", "ভাইব্র্যান্ট", "/ˈvaɪ.brənt/", "উজ্জ্বল / প্রাণশক্তিপূর্ণ"),
                RelatedWord("Graphic", "গ্রাফিক", "/ˈɡræf.ɪk/", "সুস্পষ্ট / চিত্রময়"),
                RelatedWord("Lifelike", "লাইফলাইক", "/ˈlaɪf.laɪk/", "জীবন্ত / বাস্তবসম্মত")
            ),
            antonyms = listOf(
                RelatedWord("Faded", "ফেডেড", "/ˈfeɪ.dɪd/", "ম্লান / ফিকে"),
                RelatedWord("Vague", "ভেইগ", "/veɪɡ/", "অস্পষ্ট"),
                RelatedWord("Dull", "ডাল", "/dʌl/", "নিস্তেজ / নিরস")
            )
        ),
        VocabWord(
            id = 10,
            setNumber = 1,
            word = "Cautious",
            bengaliPronunciation = "কশাস",
            ipa = "/ˈkɔː.ʃəs/",
            bengaliMeanings = "সতর্ক, সাবধানী, ভেবেচিন্তে পদক্ষেপ নেয় এমন",
            englishDefinition = "Careful to avoid potential problems or dangers.",
            bengaliExplanation = "কোনো ঝুঁকি বা ভুল এড়াতে যিনি তাড়াহুড়ো না করে ভেবেচিন্তে সিদ্ধান্ত নেন, তাকে 'Cautious' বলা হয়।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "hero",
            exampleSentence1 = "Investors remained cautious ahead of the central bank's announcement.",
            exampleTranslation1 = "কেন্দ্রীয় ব্যাংকের ঘোষণার আগে বিনিয়োগকারীরা সতর্ক অবস্থানে ছিলেন।",
            exampleSentence2 = "Drivers should be extra cautious along foggy mountain roads.",
            exampleTranslation2 = "কুয়াশাচ্ছন্ন পাহাড়ি রাস্তায় চালকদের অতিরিক্ত সতর্ক থাকা উচিত।",
            synonyms = listOf(
                RelatedWord("Prudent", "প্রুডেন্ট", "/ˈpruː.dənt/", "বিচক্ষণ / সাবধানী"),
                RelatedWord("Wary", "ওয়্যারি", "/ˈweə.ri/", "সতর্ক / সন্দিহান"),
                RelatedWord("Vigilant", "ভিজিল্যান্ট", "/ˈvɪdʒ.ɪ.lənt/", "সজাগ / সদাসতর্ক")
            ),
            antonyms = listOf(
                RelatedWord("Reckless", "রেকলেস", "/ˈrek.ləs/", "বেপরোয়া"),
                RelatedWord("Impulsive", "ইমপালসিভ", "/ɪmˈpʌl.sɪv/", "আবেগতাড়িত / হঠকারী")
            )
        ),
        VocabWord(
            id = 11,
            setNumber = 1,
            word = "Spontaneous",
            bengaliPronunciation = "স্পনটেনিয়াস",
            ipa = "/spɒnˈteɪ.ni.əs/",
            bengaliMeanings = "স্বতঃস্ফূর্ত, অকৃত্রিম, পূর্বপরিকল্পনা ছাড়া হঠাৎ ঘটে যাওয়া",
            englishDefinition = "Performed or occurring as a result of a sudden inner impulse without planning.",
            bengaliExplanation = "কোনো পূর্বপরিকল্পনা বা জোরাজুরি ছাড়াই স্বাভাবিক ও স্বতঃস্ফূর্তভাবে ঘটে যাওয়া কাজ বা প্রতিক্রিয়াকে 'Spontaneous' বলে।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "hilarious",
            exampleSentence1 = "The crowd burst into spontaneous applause after the young violinist finished.",
            exampleTranslation1 = "তরুণ বেহালাবাদক বাজানো শেষ করতেই দর্শকরা স্বতঃস্ফূর্ত করতালিতে ফেটে পড়ল।",
            exampleSentence2 = "We took a spontaneous road trip to the coast during the long weekend.",
            exampleTranslation2 = "লম্বা ছুটিতে আমরা হঠাৎ করেই উপকূলের উদ্দেশ্যে বেরিয়ে পড়লাম।",
            synonyms = listOf(
                RelatedWord("Impromptu", "ইমপ্রম্পটু", "/ɪmˈprɒmp.tʃuː/", "তাৎক্ষণিক / অপ্রস্তুত"),
                RelatedWord("Unplanned", "আনপ্ল্যানড", "/ʌnˈplænd/", "অপরিকল্পিত"),
                RelatedWord("Natural", "ন্যাচারাল", "/ˈnætʃ.ər.əl/", "স্বাভাবিক")
            ),
            antonyms = listOf(
                RelatedWord("Deliberate", "ডেলিবারেট", "/dɪˈlɪb.ər.ət/", "উদ্দেশ্যপ্রণোদিত / সুচিন্তিত"),
                RelatedWord("Rehearsed", "রিহার্সড", "/rɪˈhɜːst/", "মহড়া দেওয়া / সাজানো")
            )
        ),
        VocabWord(
            id = 12,
            setNumber = 1,
            word = "Eloquent",
            bengaliPronunciation = "এলোকোয়েন্ট",
            ipa = "/ˈel.ə.kwənt/",
            bengaliMeanings = "বাকপটু, সুবক্তা, প্রাঞ্জল ও প্রভাবশালী ভাষায় প্রকাশকারী",
            englishDefinition = "Fluent or persuasive in speaking or writing.",
            bengaliExplanation = "যিনি খুব সুন্দর, স্পষ্ট ও হৃদয়গ্রাহী ভাষায় কথা বলে বা লিখে অন্যদের মন জয় করতে পারেন, তাকে 'Eloquent' বলা হয়।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.UPPER_INTERMEDIATE,
            imageKey = "generous",
            exampleSentence1 = "She delivered an eloquent speech on girls' education that moved the whole hall.",
            exampleTranslation1 = "তিনি নারী শিক্ষার ওপর এমন একটি প্রাঞ্জল বক্তব্য দিলেন যা পুরো হলরুমকে নাড়া দিয়েছিল।",
            exampleSentence2 = "His silent expression was more eloquent than a thousand words.",
            exampleTranslation2 = "তার নীরব অভিব্যক্তি হাজার শব্দের চেয়েও বেশি অর্থবহ ছিল।",
            synonyms = listOf(
                RelatedWord("Articulate", "আর্টিকুলেট", "/ɑːˈtɪk.jə.lət/", "স্পষ্টভাষী"),
                RelatedWord("Persuasive", "পারসুয়েসিভ", "/pəˈsweɪ.sɪv/", "প্রভাবশালী / প্রত্যয়ী"),
                RelatedWord("Expressive", "এক্সপ্রেসিভ", "/ɪkˈspres.ɪv/", "অভিব্যক্তিপূর্ণ")
            ),
            antonyms = listOf(
                RelatedWord("Inarticulate", "ইনআর্টিকুলেট", "/ˌɪn.ɑːˈtɪk.jə.lət/", "অস্পষ্টভাষী"),
                RelatedWord("Hesitant", "হেজিট্যান্ট", "/ˈhez.ɪ.tənt/", "দ্বিধাগ্রস্ত")
            )
        ),
        VocabWord(
            id = 13,
            setNumber = 1,
            word = "Flexible",
            bengaliPronunciation = "ফ্লেক্সিবল",
            ipa = "/ˈflek.sə.bəl/",
            bengaliMeanings = "নমনীয়, সহজে মানিয়ে নেওয়ার যোগ্য",
            englishDefinition = "Capable of bending easily without breaking, or willing to adapt to change.",
            bengaliExplanation = "কোনো বস্তু সহজে বাঁকানো যায় বা কোনো মানুষ/নিয়ম যখন পরিস্থিতির সাথে সহজে মানিয়ে নিতে পারে, তখন তাকে 'Flexible' বলে।",
            partOfSpeech = "Adjective",
            difficulty = DifficultyLevel.MEDIUM,
            imageKey = "hero",
            exampleSentence1 = "Remote work offers a flexible schedule for parents and students.",
            exampleTranslation1 = "রিমোট কাজ অভিভাবক ও শিক্ষার্থীদের জন্য একটি নমনীয় সময়সূচি দেয়।",
            exampleSentence2 = "You need to stay flexible when traveling through changing weather.",
            exampleTranslation2 = "পরিবর্তনশীল আবহাওয়ায় ভ্রমণের সময় আপনাকে নমনীয় থাকতে হবে।",
            synonyms = listOf(
                RelatedWord("Adaptable", "অ্যাডাপ্টেবল", "/əˈdæp.tə.bəl/", "মানিয়ে নিতে সক্ষম"),
                RelatedWord("Versatile", "ভার্সাটাইল", "/ˈvɜː.sə.taɪl/", "বহুমুখী"),
                RelatedWord("Pliable", "প্লায়েবল", "/ˈplaɪ.ə.bəl/", "নমনীয়")
            ),
            antonyms = listOf(
                RelatedWord("Rigid", "রিজিড", "/ˈrɪdʒ.ɪd/", "অনমনীয় / কঠোর"),
                RelatedWord("Inflexible", "ইনফ্লেক্সিবল", "/ɪnˈflek.sə.bəl/", "অপরিবর্তনীয়")
            )
        )
    )
}

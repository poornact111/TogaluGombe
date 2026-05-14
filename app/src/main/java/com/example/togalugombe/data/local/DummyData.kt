package com.example.togalugombe.data.local

import com.example.togalugombe.data.local.entity.ArtistEntity
import com.example.togalugombe.data.local.entity.HistoryVideoEntity
import com.example.togalugombe.data.local.entity.PlayEntity
import com.example.togalugombe.data.local.entity.PuppetEntity
import com.example.togalugombe.data.local.entity.SceneEntity

object DummyData {

    val plays = listOf(
        PlayEntity(
            id = "play_1",
            nameEn = "Ramayana",
            nameKn = "ರಾಮಾಯಣ",
            description = "The epic tale of Prince Rama's journey to rescue his wife Sita from the demon king Ravana.",
            coverImageUrl = "android.resource://com.example.togalugombe/drawable/puppet_rama",
            totalScenes = 5
        ),
        PlayEntity(
            id = "play_2",
            nameEn = "Mahabharata",
            nameKn = "ಮಹಾಭಾರತ",
            description = "The grand epic narrating the Kurukshetra War and the fates of the Kaurava and the Pandava princes.",
            coverImageUrl = "android.resource://com.example.togalugombe/drawable/puppeteer_performing",
            totalScenes = 3
        ),
        PlayEntity(
            id = "play_3",
            nameEn = "Lanka Dahan",
            nameKn = "ಲಂಕಾ ದಹನ",
            description = "The heroic episode where Lord Hanuman sets the city of Lanka on fire with his burning tail.",
            coverImageUrl = "android.resource://com.example.togalugombe/drawable/puppet_ravana",
            totalScenes = 4
        )
    )

    val scenes = listOf(
        SceneEntity(
            id = "scene_1_1",
            playId = "play_1",
            titleEn = "Sita Swayamvara",
            titleKn = "ಸೀತಾ ಸ್ವಯಂವರ",
            summaryEn = "The grand event where Lord Rama breaks the divine bow of Shiva to win Princess Sita's hand in marriage. The scene is filled with suspense and celebration.",
            summaryKn = "ಭಗವಾನ್ ರಾಮನು ಸೀತೆಯನ್ನು ವಿವಾಹವಾಗಲು ಶಿವನ ದಿವ್ಯ ಧನುಸ್ಸನ್ನು ಮುರಿಯುವ ಭವ್ಯವಾದ ಘಟನೆ. ಈ ದೃಶ್ಯವು ಕುತೂಹಲ ಮತ್ತು ಆಚರಣೆಯಿಂದ ಕೂಡಿದೆ.",
            emotionalTone = "Romantic",
            charactersPresent = "Rama, Sita, Janaka, Lakshmana",
            sceneNumber = 1
        ),
        SceneEntity(
            id = "scene_1_2",
            playId = "play_1",
            titleEn = "Exile to the Forest",
            titleKn = "ವನವಾಸ",
            summaryEn = "Following Kaikeyi's demands, Rama, Sita, and Lakshmana leave Ayodhya for a 14-year exile in the Dandaka forest. A deeply emotional and tragic farewell.",
            summaryKn = "ಕೈಕೇಯಿಯ ಬೇಡಿಕೆಯ ಮೇರೆಗೆ ರಾಮ, ಸೀತಾ ಮತ್ತು ಲಕ್ಷ್ಮಣರು ಅಯೋಧ್ಯೆಯನ್ನು ತೊರೆದು ದಂಡಕಾರಣ್ಯಕ್ಕೆ 14 ವರ್ಷಗಳ ವನವಾಸಕ್ಕೆ ತೆರಳುತ್ತಾರೆ. ಅತ್ಯಂತ ಭಾವುಕ ಮತ್ತು ಕರುಣಾಜನಕ ವಿದಾಯ.",
            emotionalTone = "Tragic",
            charactersPresent = "Rama, Sita, Lakshmana, Dasharatha, Kaikeyi",
            sceneNumber = 2
        ),
        SceneEntity(
            id = "scene_1_3",
            playId = "play_1",
            titleEn = "Abduction of Sita",
            titleKn = "ಸೀತಾಪಹರಣ",
            summaryEn = "The demon king Ravana disguises himself as an ascetic and abducts Sita while Rama and Lakshmana are drawn away by the golden deer Maricha.",
            summaryKn = "ರಾಕ್ಷಸ ರಾಜ ರಾವಣನು ಸನ್ಯಾಸಿಯ ವೇಷದಲ್ಲಿ ಬಂದು ಸೀತೆಯನ್ನು ಅಪಹರಿಸುತ್ತಾನೆ, ಆ ಸಮಯದಲ್ಲಿ ರಾಮ ಮತ್ತು ಲಕ್ಷ್ಮಣರನ್ನು ಚಿನ್ನದ ಜಿಂಕೆ ಮಾರೀಚನು ದೂರ ಸೆಳೆಯುತ್ತಾನೆ.",
            emotionalTone = "Heroic",
            charactersPresent = "Sita, Ravana, Jatayu",
            sceneNumber = 3
        ),
        SceneEntity(
            id = "scene_2_1",
            playId = "play_2",
            titleEn = "The Game of Dice",
            titleKn = "ದ್ಯೂತ ಪರ್ವ",
            summaryEn = "The pivotal moment where Yudhishthira loses his kingdom, his brothers, and Draupadi in a rigged game of dice against Shakuni.",
            summaryKn = "ಯುಧಿಷ್ಠಿರನು ತನ್ನ ರಾಜ್ಯ, ತನ್ನ ಸಹೋದರರು ಮತ್ತು ದ್ರೌಪದಿಯನ್ನು ಶಕುನಿಯ ವಿರುದ್ಧದ ಮೋಸದ ಪಗಡೆಯಾಟದಲ್ಲಿ ಕಳೆದುಕೊಳ್ಳುವ ನಿರ್ಣಾಯಕ ಕ್ಷಣ.",
            emotionalTone = "Tragic",
            charactersPresent = "Yudhishthira, Duryodhana, Shakuni, Draupadi",
            sceneNumber = 1
        )
    )

    val puppets = listOf(
        PuppetEntity(
            id = "puppet_1",
            nameEn = "Hanuman",
            nameKn = "ಹನುಮಂತ",
            powersEn = "Superhuman strength, flight, changing size, devotion.",
            powersKn = "ಅಮಾನುಷ ಶಕ್ತಿ, ಹಾರಾಟ, ಗಾತ್ರ ಬದಲಾವಣೆ, ಭಕ್ತಿ.",
            symbolism = "Represents absolute devotion, courage, and selfless service. The large eyes and dynamic pose indicate readiness for action.",
            associatedPlays = "Ramayana, Lanka Dahan",
            imageUrls = "android.resource://com.example.togalugombe/drawable/puppet_rama",
            perforationDetail = "Intricate diamond and circular perforations on the chest and tail to simulate glowing jewelry when held against the light."
        ),
        PuppetEntity(
            id = "puppet_2",
            nameEn = "Ravana",
            nameKn = "ರಾವಣ",
            powersEn = "Immense physical power, master of illusion, profound knowledge.",
            powersKn = "ಅಪಾರ ದೈಹಿಕ ಶಕ್ತಿ, ಮಾಯಾವಿದ್ಯೆಯಲ್ಲಿ ನಿಪುಣ, ಆಳವಾದ ಜ್ಞಾನ.",
            symbolism = "Represents ego and the destructive nature of uncontrolled desire. The ten heads symbolize his mastery over 6 shastras and 4 vedas.",
            associatedPlays = "Ramayana, Lanka Dahan",
            imageUrls = "android.resource://com.example.togalugombe/drawable/puppet_ravana",
            perforationDetail = "Dense, aggressive perforations around the multiple crowns and weapons to emphasize dominance."
        ),
        PuppetEntity(
            id = "puppet_3",
            nameEn = "Sita",
            nameKn = "ಸೀತೆ",
            powersEn = "Purity, resilience, unwavering faith.",
            powersKn = "ಪಾವಿತ್ರ್ಯತೆ, ಸ್ಥೈರ್ಯ, ಅಚಲ ನಂಬಿಕೆ.",
            symbolism = "Represents ideal feminine virtues, patience, and connection to mother earth.",
            associatedPlays = "Ramayana",
            imageUrls = "android.resource://com.example.togalugombe/drawable/puppet_rama",
            perforationDetail = "Delicate floral perforations indicating gentleness, with a translucent red-hued dye for the saree."
        )
    )

    val artists = listOf(
        ArtistEntity(
            id = "artist_1",
            nameEn = "Narayanappa",
            nameKn = "ನಾರಾಯಣಪ್ಪ",
            bioEn = "A master puppeteer with over 40 years of experience. Narayanappa specializes in crafting the translucent leather puppets and performing the heroic epics.",
            bioKn = "40 ವರ್ಷಗಳಿಗೂ ಹೆಚ್ಚು ಅನುಭವ ಹೊಂದಿರುವ ಪ್ರವೀಣ ಗೊಂಬೆಯಾಟಗಾರ. ನಾರಾಯಣಪ್ಪ ಅವರು ಪಾರದರ್ಶಕ ಚರ್ಮದ ಗೊಂಬೆಗಳನ್ನು ತಯಾರಿಸುವಲ್ಲಿ ಮತ್ತು ವೀರ ಮಹಾಕಾವ್ಯಗಳನ್ನು ಪ್ರದರ್ಶಿಸುವಲ್ಲಿ ಪರಿಣತಿ ಹೊಂದಿದ್ದಾರೆ.",
            locationEn = "Bellary, Karnataka",
            locationKn = "ಬಳ್ಳಾರಿ, ಕರ್ನಾಟಕ",
            contactInfo = "Contact for performances and puppet sales: +91 9876543210",
            avatarUrl = "android.resource://com.example.togalugombe/drawable/puppeteer_performing",
            galleryUrls = "android.resource://com.example.togalugombe/drawable/puppet_rama,android.resource://com.example.togalugombe/drawable/puppet_ravana"
        ),
        ArtistEntity(
            id = "artist_2",
            nameEn = "Saraswathi Bai",
            nameKn = "ಸರಸ್ವತಿ ಬಾಯಿ",
            bioEn = "One of the few female lead singers in the Togalu Gombe tradition. Her powerful voice brings the tragic and emotional scenes of the epics to life.",
            bioKn = "ತೊಗಲು ಗೊಂಬೆ ಸಂಪ್ರದಾಯದ ಕೆಲವೇ ಮಹಿಳಾ ಪ್ರಮುಖ ಗಾಯಕರಲ್ಲಿ ಒಬ್ಬರು. ಇವರ ಶಕ್ತಿಯುತ ಧ್ವನಿಯು ಮಹಾಕಾವ್ಯಗಳ ಕರುಣಾಜನಕ ಮತ್ತು ಭಾವನಾತ್ಮಕ ದೃಶ್ಯಗಳಿಗೆ ಜೀವ ತುಂಬುತ್ತದೆ.",
            locationEn = "Tumkur, Karnataka",
            locationKn = "ತುಮಕೂರು, ಕರ್ನಾಟಕ",
            contactInfo = "Email: saraswathi.puppets@example.com",
            avatarUrl = "android.resource://com.example.togalugombe/drawable/puppeteer_performing",
            galleryUrls = "android.resource://com.example.togalugombe/drawable/puppet_rama"
        )
    )

    val videos = listOf(
        HistoryVideoEntity(
            id = "video_1",
            titleEn = "The Making of a Togalu Gombe",
            titleKn = "ತೊಗಲು ಗೊಂಬೆಯ ತಯಾರಿಕೆ",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
            thumbnailUrl = "android.resource://com.example.togalugombe/drawable/puppeteer_performing",
            durationSeconds = 125,
            topicTag = "Craftsmanship",
            captionUrlEn = "",
            captionUrlKn = ""
        ),
        HistoryVideoEntity(
            id = "video_2",
            titleEn = "Lanka Dahan Performance Highlights",
            titleKn = "ಲಂಕಾ ದಹನ ಪ್ರದರ್ಶನದ ತುಣುಕುಗಳು",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
            thumbnailUrl = "android.resource://com.example.togalugombe/drawable/puppet_ravana",
            durationSeconds = 240,
            topicTag = "Performance",
            captionUrlEn = "",
            captionUrlKn = ""
        )
    )
}

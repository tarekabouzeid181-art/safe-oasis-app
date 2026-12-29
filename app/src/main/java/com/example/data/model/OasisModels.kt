package com.example.data.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.AnxietyAccent
import com.example.ui.theme.AnxietyCard
import com.example.ui.theme.AnxietyMint
import com.example.ui.theme.CalmCardColor
import com.example.ui.theme.CourageCardColor
import com.example.ui.theme.DepressionAccent
import com.example.ui.theme.DepressionCard
import com.example.ui.theme.DepressionSky
import com.example.ui.theme.FocusCardColor
import com.example.ui.theme.LonelinessAccent
import com.example.ui.theme.LonelinessCard
import com.example.ui.theme.LonelinessDusk
import com.example.ui.theme.SafetyAccent
import com.example.ui.theme.SafetyButtercream
import com.example.ui.theme.SafetyCard

enum class AgeMode(val label: String, val subtitle: String) {
    EARLY_EXPLORERS_4_7(
        label = "Ages 4–7",
        subtitle = "Early Explorers · Visual stories & gentle sensory play"
    ),
    OLDER_NAVIGATORS_8_12(
        label = "Ages 8–12",
        subtitle = "Older Navigators · Real-life stories & reframing cards"
    )
}

enum class EmotionIsland(
    val id: String,
    val title: String,
    val shortTitle: String,
    val feelingWord: String,
    val bgColor: Color,
    val accentColor: Color,
    val cardColor: Color,
    val companionMoodLabel: String,
    val earlyExplorerStory: String,
    val olderNavigatorStory: String,
    val validationText: String,
    val cardRewardId: String
) {
    DEPRESSION(
        id = "depression",
        title = "Heavy Cloud Island",
        shortTitle = "Depression",
        feelingWord = "Heavy & Low",
        bgColor = DepressionSky,
        accentColor = DepressionAccent,
        cardColor = DepressionCard,
        companionMoodLabel = "Gentle & Quiet",
        earlyExplorerStory = "Sometimes a soft gray cloud sits over our day, and everything feels slow and sleepy. That is okay. Clouds always float along in their own time.",
        olderNavigatorStory = "Sadness or feeling really low can feel like carrying an invisible backpack full of wet sand. Even things you usually love might feel far away right now—and you never have to pretend you are fine.",
        validationText = "This feeling is not your enemy. Your mind and body are asking for extra gentleness and rest.",
        cardRewardId = "card_calm_cloud"
    ),
    ANXIETY(
        id = "anxiety",
        title = "Flutter Breeze Island",
        shortTitle = "Anxiety",
        feelingWord = "Worried & Fast",
        bgColor = AnxietyMint,
        accentColor = AnxietyAccent,
        cardColor = AnxietyCard,
        companionMoodLabel = "Catching Breath",
        earlyExplorerStory = "Your tummy might feel like fluttering butterflies and your heart goes thump-thump! That is your body's alarm helper trying to keep you safe.",
        olderNavigatorStory = "Worry often shows up as 'what-if' thoughts racing ahead into the future. Your nervous system is trying to protect you, even when you are actually safe right here in this moment.",
        validationText = "You do not have to chase every worry thought. One slow breath tells your body it is safe to settle.",
        cardRewardId = "card_focus_breeze"
    ),
    SAFETY(
        id = "safety",
        title = "Safe Harbor Island",
        shortTitle = "Safety",
        feelingWord = "Need Protection",
        bgColor = SafetyButtercream,
        accentColor = SafetyAccent,
        cardColor = SafetyCard,
        companionMoodLabel = "Brave Shield",
        earlyExplorerStory = "Nobody is ever allowed to hurt your body, scare you, or ask you to keep unsafe secrets. You deserve to feel safe and cared for every day.",
        olderNavigatorStory = "If someone is hurting you, making you feel unsafe, crossing your boundaries, or telling you to keep a scary secret, it is never your fault. Telling a safe grown-up is always the right step.",
        validationText = "It is NEVER your fault. Your voice matters, and safe adults want to listen and help.",
        cardRewardId = "card_courage_shield"
    ),
    LONELINESS(
        id = "loneliness",
        title = "Starlight Cove Island",
        shortTitle = "Loneliness",
        feelingWord = "Left Out & Quiet",
        bgColor = LonelinessDusk,
        accentColor = LonelinessAccent,
        cardColor = LonelinessCard,
        companionMoodLabel = "Warm Starlight",
        earlyExplorerStory = "Sometimes it feels like nobody sees you or wants to play. Even when the room feels quiet, you are still loved and you belong.",
        olderNavigatorStory = "Loneliness can happen even when you are around other people—like sitting alone at lunch or feeling misunderstood. Feeling disconnected hurts, and reaching out to one safe person helps.",
        validationText = "Needing connection is human and good. You are never too much, and you are not alone.",
        cardRewardId = "card_courage_star"
    )
}

enum class BodyZone(
    val id: String,
    val label: String,
    val sensationHint: String
) {
    HEAD("head", "Head & Mind", "Busy thoughts, tight brow, or foggy head"),
    SHOULDERS("shoulders", "Shoulders & Arms", "Raised, tense, or heavy like carrying bricks"),
    CHEST("chest", "Chest & Heart", "Fast beats, tight squeeze, or quiet ache"),
    TUMMY("tummy", "Tummy", "Fluttering butterflies, knots, or sinking feeling"),
    LEGS("legs", "Legs & Feet", "Restless wiggles, jelly knees, or super heavy feet")
}

data class FoundationalFeeling(
    val id: String,
    val name: String,
    val color: Color,
    val buddyLine: String,
    val bodyTip: String
)

val FOUNDATIONAL_FEELINGS_4_7 = listOf(
    FoundationalFeeling(
        id = "joy",
        name = "Joy",
        color = Color(0xFFF3CF7A),
        buddyLine = "Joy feels like warm sunshine bubbles inside!",
        bodyTip = "Notice your bright smile and bouncy shoulders."
    ),
    FoundationalFeeling(
        id = "sadness",
        name = "Sadness",
        color = Color(0xFF8AA8C7),
        buddyLine = "Sadness helps tears wash out a heavy heart. It is okay to cry.",
        bodyTip = "Put a soft hand on your chest and take one cozy breath."
    ),
    FoundationalFeeling(
        id = "anger",
        name = "Anger",
        color = Color(0xFFD9826C),
        buddyLine = "Anger says 'Hey, something feels unfair!' Let's cool the volcano gently.",
        bodyTip = "Squeeze your hands tight for 3 seconds, then let them go floppy."
    ),
    FoundationalFeeling(
        id = "fear",
        name = "Fear",
        color = Color(0xFF9C8EB8),
        buddyLine = "Fear is your tummy alarm saying 'I need a safe grown-up near me.'",
        bodyTip = "Look around and name 3 cozy colors you can see right now."
    ),
    FoundationalFeeling(
        id = "shame",
        name = "Shame",
        color = Color(0xFF92B49A),
        buddyLine = "Making a mistake never makes you a bad kid. You are still lovable.",
        bodyTip = "Give yourself a gentle butterfly hug across your shoulders."
    )
)

data class ReframingCard(
    val id: String,
    val island: EmotionIsland,
    val toughThought: String,
    val gentleReframe: String
)

val COGNITIVE_REFRAMING_CARDS = listOf(
    ReframingCard(
        id = "rf1",
        island = EmotionIsland.DEPRESSION,
        toughThought = "\"I'm a failure and nothing goes right.\"",
        gentleReframe = "\"That was really hard, and it's okay to rest. I can try again or ask for help.\""
    ),
    ReframingCard(
        id = "rf2",
        island = EmotionIsland.DEPRESSION,
        toughThought = "\"I'll feel sad like this forever.\"",
        gentleReframe = "\"Feelings are like weather—even heavy storms slowly pass when I don't carry them alone.\""
    ),
    ReframingCard(
        id = "rf3",
        island = EmotionIsland.ANXIETY,
        toughThought = "\"Everyone is going to laugh at me.\"",
        gentleReframe = "\"My brain is guessing the worst. Most people are focused on their own day, and I am safe.\""
    ),
    ReframingCard(
        id = "rf4",
        island = EmotionIsland.ANXIETY,
        toughThought = "\"If I make one mistake, everything is ruined.\"",
        gentleReframe = "\"Mistakes are how brains learn. One bump doesn't erase all the good things about me.\""
    ),
    ReframingCard(
        id = "rf5",
        island = EmotionIsland.SAFETY,
        toughThought = "\"Maybe I caused this or I'll get in trouble if I tell.\"",
        gentleReframe = "\"An adult's hurtful choice is NEVER my fault. Safe grown-ups want to hear the truth and protect me.\""
    ),
    ReframingCard(
        id = "rf6",
        island = EmotionIsland.LONELINESS,
        toughThought = "\"Nobody likes me or wants me around.\"",
        gentleReframe = "\"Feeling left out hurts, but my worth doesn't shrink. There are people who care about me.\""
    )
)

val SAFETY_SCRIPTS = listOf(
    "\"It is NEVER your fault if someone hurts you, scares you, or crosses your boundaries.\"",
    "\"My body belongs to me. No one should touch me or ask me to keep unsafe secrets.\"",
    "\"If a grown-up or older kid makes me feel scared or confused, I tell a safe adult right away.\"",
    "\"If the first grown-up doesn't listen, I keep telling another safe adult until someone helps.\""
)

val JAR_OF_WARMTH_NOTES = listOf(
    "You are never truly alone—there are people cheering for your gentle heart.",
    "You are loved just for being you, even on quiet or messy days.",
    "Someone out there is glad you are in the world today.",
    "Your feelings matter, and your story deserves to be heard.",
    "Asking a safe friend or grown-up for company is a brave, warm thing to do.",
    "Even the smallest star shines in a big sky—your light matters."
)

enum class CardCategory(val label: String, val color: Color) {
    CALM("Calm", CalmCardColor),
    FOCUS("Focus", FocusCardColor),
    COURAGE("Courage", CourageCardColor)
}

data class AffirmationCardTemplate(
    val id: String,
    val category: CardCategory,
    val title: String,
    val message: String,
    val sourceLabel: String
)

val ALL_AFFIRMATION_CARDS = listOf(
    AffirmationCardTemplate(
        id = "card_calm_cloud",
        category = CardCategory.CALM,
        title = "Soft Cloud Keeper",
        message = "Even on slow, heavy days, gentleness helps your heart breathe.",
        sourceLabel = "Heavy Cloud Island"
    ),
    AffirmationCardTemplate(
        id = "card_focus_breeze",
        category = CardCategory.FOCUS,
        title = "Steady Breeze Listener",
        message = "One slow breath brings your mind gently back to right here, right now.",
        sourceLabel = "Flutter Breeze Island"
    ),
    AffirmationCardTemplate(
        id = "card_courage_shield",
        category = CardCategory.COURAGE,
        title = "Voice of Courage",
        message = "Your safety always comes first. Speaking up to a safe adult is powerful.",
        sourceLabel = "Safe Harbor Island"
    ),
    AffirmationCardTemplate(
        id = "card_courage_star",
        category = CardCategory.COURAGE,
        title = "Starlight Connector",
        message = "You belong, you are lovable, and reaching out builds warm bridges.",
        sourceLabel = "Starlight Cove Island"
    ),
    AffirmationCardTemplate(
        id = "card_calm_wave",
        category = CardCategory.CALM,
        title = "Ocean Breath Friend",
        message = "Just like ocean waves, big feelings rise up and softly roll back out.",
        sourceLabel = "Breathing Studio"
    ),
    AffirmationCardTemplate(
        id = "card_focus_kindness",
        category = CardCategory.FOCUS,
        title = "Kindness Builder",
        message = "Listening with care makes your whole neighborhood feel safer and warmer.",
        sourceLabel = "City of Kindness"
    )
)

data class KindnessOption(
    val text: String,
    val response: String,
    val caregiverPrompt: String
)

data class KindnessScenario(
    val id: String,
    val title: String,
    val sceneText: String,
    val options: List<KindnessOption>
)

val KINDNESS_SCENARIOS = listOf(
    KindnessScenario(
        id = "k1",
        title = "The Dropped Lunch Tray",
        sceneText = "In the school cafeteria, Leo trips and his apple and crackers scatter across the floor. Some kids stare and Leo's face turns bright red.",
        options = listOf(
            KindnessOption(
                text = "Kneel down and help pick up the tray with a friendly smile",
                response = "Leo lets out a huge sigh of relief! Helping side-by-side turns an embarrassing moment into kindness.",
                caregiverPrompt = "Ask together: Has someone ever helped you when you felt embarrassed?"
            ),
            KindnessOption(
                text = "Say 'It happens to everyone!' and walk with him to get a napkin",
                response = "Normalizing mistakes helps shame shrink away fast. Leo feels safe instead of alone!",
                caregiverPrompt = "Ask together: What kind words help most after an accident?"
            )
        )
    ),
    KindnessScenario(
        id = "k2",
        title = "Quiet Bench at Recess",
        sceneText = "Maya is sitting by herself on the bench hugging her knees while everyone else is playing tag.",
        options = listOf(
            KindnessOption(
                text = "Walk over and ask, 'Want to sit together or join our game?'",
                response = "Giving Maya a low-pressure choice makes her feel seen without forcing her.",
                caregiverPrompt = "Ask together: How can we tell when a friend wants company vs quiet space?"
            ),
            KindnessOption(
                text = "Bring over a piece of chalk and draw a friendly picture nearby",
                response = "Quiet parallel play is super gentle! Maya smiles and picks up a piece of chalk too.",
                caregiverPrompt = "Ask together: What calm activity makes it easier to connect?"
            )
        )
    ),
    KindnessScenario(
        id = "k3",
        title = "Nervous Before Reading Aloud",
        sceneText = "Your classmate Sam's hands are shaking before his turn to read a poem in front of the class.",
        options = listOf(
            KindnessOption(
                text = "Give him a quiet thumbs-up and listen calmly without rushing",
                response = "Sam notices your encouraging eyes, takes a steady breath, and begins.",
                caregiverPrompt = "Ask together: What helps your body feel steadier when all eyes are on you?"
            ),
            KindnessOption(
                text = "Clap warmly afterward and say 'You did great!'",
                response = "Warm encouragement reminds Sam that trying bravely matters more than being perfect.",
                caregiverPrompt = "Ask together: Who makes you feel brave when you try something new?"
            )
        )
    )
)

data class SleepChapter(
    val title: String,
    val storyText: String,
    val dimLevel: Float
)

val SLEEP_JOURNEY_CHAPTERS = listOf(
    SleepChapter(
        title = "1. Twilight Arrives",
        storyText = "The daytime sun tucks itself behind soft sage hills. Pebble the Shell Spirit curls into a cozy warm blanket of moss, listening to the quiet crickets.",
        dimLevel = 0.15f
    ),
    SleepChapter(
        title = "2. Heavy Thoughts Rest in a Basket",
        storyText = "Any worries, big feelings, or busy thoughts from today can gently hop into a woven starlight basket beside your bed. You don't have to hold them overnight.",
        dimLevel = 0.35f
    ),
    SleepChapter(
        title = "3. Warm Toes to Soft Ears",
        storyText = "Let your toes wiggle once and grow heavy like warm pebbles. Let your tummy rise and fall like a calm boat. Let your shoulders melt into the pillow.",
        dimLevel = 0.55f
    ),
    SleepChapter(
        title = "4. Safe Under the Crescent Moon",
        storyText = "Safe people are nearby, tomorrow can wait, and your body knows how to rest. Goodnight, gentle explorer.",
        dimLevel = 0.72f
    )
)

data class ParentConversationPrompt(
    val ageGroup: AgeMode,
    val topic: String,
    val promptText: String
)

val PARENT_CONVERSATION_PROMPTS = listOf(
    ParentConversationPrompt(
        AgeMode.EARLY_EXPLORERS_4_7,
        "Body Clues",
        "\"Where did your feelings visit in your body today—your tummy, chest, or shoulders?\""
    ),
    ParentConversationPrompt(
        AgeMode.EARLY_EXPLORERS_4_7,
        "Safety & Secrets",
        "\"Remember, in our family we never keep scary or uncomfortable secrets. Who are 3 safe grown-ups you can always tell?\""
    ),
    ParentConversationPrompt(
        AgeMode.EARLY_EXPLORERS_4_7,
        "Gentle Repair",
        "\"When your anger volcano rumbled today, what helped it cool down gently?\""
    ),
    ParentConversationPrompt(
        AgeMode.OLDER_NAVIGATORS_8_12,
        "Reframing Hard Days",
        "\"Was there a tough thought today that felt true in the moment, and what would you tell a good friend thinking that?\""
    ),
    ParentConversationPrompt(
        AgeMode.OLDER_NAVIGATORS_8_12,
        "Connection Check",
        "\"Did you feel left out or lonely at any point today? Would you like advice, or just for me to listen?\""
    ),
    ParentConversationPrompt(
        AgeMode.OLDER_NAVIGATORS_8_12,
        "Boundaries & Voice",
        "\"If anyone ever crosses a boundary or makes you uneasy online or offline, how can we make it super easy to tell me right away?\""
    )
)

enum class CalmingTrack(val id: String, val title: String, val subtitle: String) {
    OCEAN_WAVES("ocean", "Gentle Ocean Surf", "Slow rhythmic tide wash"),
    SOFT_RAIN("rain", "Warm Meadow Rain", "Soft droplets & gentle hum"),
    FOREST_BREEZE("forest", "Sage Forest Breeze", "Warm harmonic drone & wind")
}

val STARTER_GARDEN_SEEDS = listOf(
    "patience" to ("Patience" to "Growing calmly one slow day at a time."),
    "kindness" to ("Kindness" to "Warm care for yourself and others."),
    "creativity" to ("Creativity" to "Finding new gentle ways through tough moments."),
    "bravery" to ("Bravery" to "Speaking up and asking a safe adult for help."),
    "curiosity" to ("Curiosity" to "Noticing feelings without judging them.")
)

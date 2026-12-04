package com.nezyops.dailyverse

import java.util.Calendar
import java.util.TimeZone

data class Verse(val reference: String, val text: String)

object VerseProvider {

    // 70 real verses - ESV wording (short, teen-friendly verses)
    private val verses: List<Verse> = listOf(
        Verse("Psalm 23:1", "The LORD is my shepherd; I shall not want."),
        Verse("Psalm 46:1", "God is our refuge and strength, a very present help in trouble."),
        Verse("Psalm 119:105", "Your word is a lamp to my feet and a light to my path."),
        Verse("Proverbs 3:5", "Trust in the LORD with all your heart, and do not lean on your own understanding."),
        Verse("Jeremiah 29:11", "For I know the plans I have for you, declares the LORD, plans for welfare and not for evil, to give you a future and a hope."),
        Verse("Philippians 4:13", "I can do all things through him who strengthens me."),
        Verse("John 3:16", "For God so loved the world, that he gave his only Son, that whoever believes in him should not perish but have eternal life."),
        Verse("Isaiah 41:10", "Fear not, for I am with you; be not dismayed, for I am your God; I will strengthen you, I will help you, I will uphold you with my righteous right hand."),
        Verse("Matthew 11:28", "Come to me, all who labor and are heavy laden, and I will give you rest."),
        Verse("Psalm 27:1", "The LORD is my light and my salvation; whom shall I fear? The LORD is the stronghold of my life; of whom shall I be afraid?"),
        Verse("Psalm 121:1", "I lift up my eyes to the hills. From where does my help come?"),
        Verse("Joshua 1:9", "Be strong and courageous. Do not be frightened, and do not be dismayed, for the LORD your God is with you wherever you go."),
        Verse("Psalm 46:10", "Be still, and know that I am God."),
        Verse("Psalm 118:24", "This is the day that the LORD has made; let us rejoice and be glad in it."),
        Verse("Proverbs 1:7", "The fear of the LORD is the beginning of knowledge; fools despise wisdom and instruction."),
        Verse("Psalm 19:14", "Let the words of my mouth and the meditation of my heart be acceptable in your sight, O LORD, my rock and my redeemer."),
        Verse("Psalm 32:8", "I will instruct you and teach you in the way you should go; I will guide you with my eye."),
        Verse("Psalm 37:4", "Delight yourself in the LORD, and he will give you the desires of your heart."),
        Verse("Psalm 40:1", "I waited patiently for the LORD; he inclined to me and heard my cry."),
        Verse("Psalm 55:22", "Cast your burden on the LORD, and he will sustain you."),
        Verse("Psalm 62:1", "For God alone my soul waits in silence; from him comes my salvation."),
        Verse("Psalm 84:11", "For the LORD God is a sun and shield; the LORD bestows favor and honor."),
        Verse("Psalm 91:1", "He who dwells in the shelter of the Most High will abide in the shadow of the Almighty."),
        Verse("Psalm 100:3", "Know that the LORD, he is God! It is he who made us, and we are his."),
        Verse("Psalm 103:1", "Bless the LORD, O my soul, and all that is within me, bless his holy name!"),
        Verse("Psalm 107:1", "Oh give thanks to the LORD, for he is good, for his steadfast love endures forever!"),
        Verse("Psalm 139:14", "I praise you, for I am fearfully and wonderfully made."),
        Verse("Psalm 143:8", "Let me hear in the morning of your steadfast love, for in you I trust."),
        Verse("Proverbs 3:6", "In all your ways acknowledge him, and he will make straight your paths."),
        Verse("Proverbs 4:23", "Keep your heart with all vigilance, for from it flow the springs of life."),
        Verse("Proverbs 16:3", "Commit your work to the LORD, and your plans will be established."),
        Verse("Proverbs 18:10", "The name of the LORD is a strong tower; the righteous man runs into it and is safe."),
        Verse("Proverbs 22:6", "Train up a child in the way he should go; even when he is old he will not depart from it."),
        Verse("Isaiah 40:31", "But they who wait for the LORD shall renew their strength; they shall mount up with wings like eagles."),
        Verse("Isaiah 40:8", "The grass withers, the flower fades, but the word of our God will stand forever."),
        Verse("Jeremiah 17:7", "Blessed is the man who trusts in the LORD, whose trust is the LORD."),
        Verse("Lamentations 3:22-23", "The steadfast love of the LORD never ceases; his mercies never come to an end; they are new every morning; great is your faithfulness."),
        Verse("Micah 7:8", "Do not rejoice over me, O my enemy; when I fall, I shall rise."),
        Verse("Matthew 6:33", "But seek first the kingdom of God and his righteousness, and all these things will be added to you as well."),
        Verse("Matthew 7:7", "Ask, and it will be given to you; seek, and you will find; knock, and it will be opened to you."),
        Verse("Matthew 22:37", "You shall love the Lord your God with all your heart and with all your soul and with all your mind."),
        Verse("Mark 10:27", "With man it is impossible, but not with God. For all things are possible with God."),
        Verse("John 8:12", "I am the light of the world. Whoever follows me will not walk in darkness, but will have the light of life."),
        Verse("John 14:6", "I am the way, and the truth, and the life. No one comes to the Father except through me."),
        Verse("John 14:27", "Peace I leave with you; my peace I give to you. Not as the world gives do I give to you. Let not your hearts be troubled, neither let them be afraid."),
        Verse("John 15:13", "Greater love has no one than this, that someone lay down his life for his friends."),
        Verse("Romans 8:28", "And we know that for those who love God all things work together for good, for those who are called according to his purpose."),
        Verse("Romans 8:31", "If God is for us, who can be against us?"),
        Verse("Romans 12:2", "Do not be conformed to this world, but be transformed by the renewal of your mind."),
        Verse("Romans 15:13", "May the God of hope fill you with all joy and peace in believing, so that by the power of the Holy Spirit you may abound in hope."),
        Verse("1 Corinthians 10:13", "God is faithful, and he will not let you be tempted beyond your ability, but with the temptation he will also provide the way of escape."),
        Verse("2 Corinthians 5:17", "Therefore, if anyone is in Christ, he is a new creation. The old has passed away; behold, the new has come."),
        Verse("Galatians 5:22", "But the fruit of the Spirit is love, joy, peace, patience, kindness, goodness, faithfulness."),
        Verse("Ephesians 2:8", "For by grace you have been saved through faith. And this is not your own doing; it is the gift of God."),
        Verse("Philippians 4:6", "Do not be anxious about anything, but in everything by prayer and supplication with thanksgiving let your requests be made known to God."),
        Verse("Philippians 4:19", "And my God will supply every need of yours according to his riches in glory in Christ Jesus."),
        Verse("1 Thessalonians 5:17", "Pray without ceasing."),
        Verse("2 Timothy 1:7", "For God gave us a spirit not of fear but of power and love and self-control."),
        Verse("Hebrews 11:1", "Now faith is the assurance of things hoped for, the conviction of things not seen."),
        Verse("James 1:5", "If any of you lacks wisdom, let him ask God, who gives generously to all without reproach, and it will be given him."),
        Verse("1 Peter 5:7", "Cast all your anxieties on him because he cares for you."),
        Verse("1 John 4:8", "Anyone who does not love does not know God, for God is love."),
        Verse("Revelation 3:20", "Behold, I stand at the door and knock. If anyone hears my voice and opens the door, I will come in to him."),
        Verse("Revelation 21:4", "He will wipe away every tear from their eyes, and death shall be no more, neither shall there be mourning, nor crying, nor pain anymore."),
        Verse("Psalm 103:13", "As a father shows compassion to his children, so the LORD shows compassion to those who fear him."),
        Verse("Proverbs 2:6", "For the LORD gives wisdom; from his mouth come knowledge and understanding."),
        Verse("Genesis 1:1", "In the beginning, God created the heavens and the earth."),
        Verse("Exodus 14:14", "The LORD will fight for you, and you have only to be silent."),
        Verse("Luke 15:20", "And he arose and came to his father. But while he was still a long way off, his father saw him and was filled with compassion."),
        Verse("Malachi 4:2", "But for you who fear my name, the sun of righteousness shall rise with healing in its wings.")
    )

    fun verseForToday(): Verse = verseForDate(Calendar.getInstance(TimeZone.getTimeZone("Africa/Johannesburg")))

    fun verseForDate(cal: Calendar): Verse {
        val days = cal.get(Calendar.DAY_OF_YEAR) + cal.get(Calendar.YEAR) * 366
        val idx = ((days % verses.size) + verses.size) % verses.size
        return verses[idx]
    }

    fun todayKey(): String {
        val cal = Calendar.getInstance(TimeZone.getTimeZone("Africa/Johannesburg"))
        return String.format("%04d-%02d-%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.DAY_OF_MONTH))
    }
}

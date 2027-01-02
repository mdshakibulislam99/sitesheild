package com.siteshield.blocker.ui

internal data class BuiltInCategoryPack(
    val id: String,
    val name: String,
    val category: String,
    val group: String, // "protection" or "distractions"
    val description: String,
    val scopeNote: String,
    val domains: List<String>,
    val keywords: List<String> = emptyList()
)

internal val BUILT_IN_PACKS = listOf(
    BuiltInCategoryPack(
        id = "adult",
        name = "Adult content",
        category = "Adult",
        group = "protection",
        description = "Porn, adult video portals, live cams & explicit keywords.",
        scopeNote = "Independent · Social media and everyday browsing stay open",
        domains = listOf(
            "pornhub.com", "xvideos.com", "xnxx.com", "xhamster.com", "redtube.com",
            "youporn.com", "onlyfans.com", "chaturbate.com", "spankbang.com", "stripchat.com",
            "brazzers.com", "tube8.com", "eporner.com", "xtube.com", "livejasmin.com",
            "cam4.com", "bongacams.com", "myfreecams.com", "tnaflix.com", "drtuber.com",
            "beeg.com", "txxx.com", "hclips.com", "vporn.com"
        ),
        keywords = listOf("porn", "xxx", "nsfw", "hentai", "xvideo", "redtube", "chaturbate", "camgirl")
    ),
    BuiltInCategoryPack(
        id = "gambling",
        name = "Gambling",
        category = "Gambling",
        group = "protection",
        description = "Online casinos, sportsbooks, poker & betting networks.",
        scopeNote = "Independent · Targets gambling and betting websites only",
        domains = listOf(
            "bet365.com", "draftkings.com", "fanduel.com", "stake.com", "pokerstars.com",
            "betway.com", "888casino.com", "1xbet.com", "williamhill.com", "betmgm.com",
            "caesars.com", "bovada.lv", "unibet.com", "ladbrokes.com", "paddypower.com",
            "betfair.com", "bwin.com", "22bet.com", "parimatch.com", "roobet.com"
        ),
        keywords = listOf("casino", "betting", "sportsbook", "roulette", "blackjack", "slots", "wager")
    ),
    BuiltInCategoryPack(
        id = "social",
        name = "Social media",
        category = "Social",
        group = "distractions",
        description = "Social feeds, timelines, forums & image boards.",
        scopeNote = "Separate option · Toggle without touching Adult or Gambling",
        domains = listOf(
            "instagram.com", "facebook.com", "x.com", "twitter.com",
            "snapchat.com", "threads.net", "reddit.com", "pinterest.com",
            "tumblr.com", "bsky.app", "mastodon.social", "quora.com",
            "9gag.com", "imgur.com", "weibo.com", "vk.com"
        )
    ),
    BuiltInCategoryPack(
        id = "short_video",
        name = "Short Video",
        category = "Short Video",
        group = "distractions",
        description = "TikTok, vertical short-video feeds, Reels & Shorts.",
        scopeNote = "Separate option · Keeps regular social sites independent",
        domains = listOf(
            "tiktok.com", "kwai.com", "likee.video", "triller.co",
            "mojapp.in", "josh.in", "sharechat.com", "douyin.com",
            "clapperapp.com", "rednote.com"
        ),
        keywords = listOf("shorts", "reels", "tiktok", "fyp", "foryou")
    ),
    BuiltInCategoryPack(
        id = "video",
        name = "Video & Streaming",
        category = "Video",
        group = "distractions",
        description = "Long-form video platforms, anime & TV streaming.",
        scopeNote = "Separate option · Independent from Short Video & Social Media",
        domains = listOf(
            "youtube.com", "netflix.com", "hulu.com", "disneyplus.com", "primevideo.com",
            "vimeo.com", "max.com", "peacocktv.com", "paramountplus.com", "crunchyroll.com",
            "dailymotion.com", "pluto.tv", "tubitv.com", "rumble.com"
        )
    ),
    BuiltInCategoryPack(
        id = "gaming",
        name = "Gaming & Streams",
        category = "Gaming",
        group = "distractions",
        description = "Live game streams, storefronts & browser game hubs.",
        scopeNote = "Separate option · Targets gaming portals only",
        domains = listOf(
            "twitch.tv", "steampowered.com", "ign.com", "poki.com", "chess.com",
            "kick.com", "roblox.com", "crazygames.com", "miniclip.com", "epicgames.com",
            "lichess.org", "kongregate.com", "itch.io", "gamespot.com"
        )
    ),
    BuiltInCategoryPack(
        id = "shopping",
        name = "Online Shopping",
        category = "Shopping",
        group = "distractions",
        description = "Global retail marketplaces, fast fashion & e-commerce.",
        scopeNote = "Separate option · Targets shopping marketplaces only",
        domains = listOf(
            "amazon.com", "ebay.com", "temu.com", "aliexpress.com", "shein.com",
            "etsy.com", "walmart.com", "target.com", "bestbuy.com", "flipkart.com",
            "shopee.com", "wish.com", "asos.com", "zara.com"
        )
    )
)

package com.decibel.musicplayer

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
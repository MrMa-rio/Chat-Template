package com.marsn.chattemplate

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
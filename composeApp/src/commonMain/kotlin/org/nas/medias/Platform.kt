package org.nas.medias

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
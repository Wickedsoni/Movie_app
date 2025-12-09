package org.wickedcoder.mymood

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
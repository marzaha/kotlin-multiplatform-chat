package org.dev.chat

class JVMPlatform: Platform {
    override val name: String = "jvm"
}

actual fun getPlatform(): Platform = JVMPlatform()
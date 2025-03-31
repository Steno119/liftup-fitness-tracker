package com.example.fitnessappcs446team14.types

class Password(private var password: CharArray = charArrayOf()) {
    val size: Int
        get() = password.size

    var currentPassword: Password
        get() = this
        set(newPassword) {
            password.fill('\u0000')
            password = newPassword.password.copyOf()
        }

    val value: CharArray
        get() = password

    override fun toString(): String {
        return String(password)

    }

    override fun equals(other: Any?): Boolean {
        if (other !is Password) return false
        if (this === other) return true

        return password.contentEquals(other.password)
    }

    override fun hashCode(): Int {
        return password.contentHashCode()
    }

    fun clear() {
        password.fill('\u0000')
        password = CharArray(0)
    }
}
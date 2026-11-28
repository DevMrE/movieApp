package com.kmp.movieapp.core.util.string

import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.contract

fun String.clearInput() = this.trim().replace("\\s+".toRegex(), " ")

inline fun <T> Iterable<T>?.toPrefixedString(
    crossinline transform: (T) -> String?,
    separator: String,
    prefix: String = ""
): String? {
    val list = this
        ?.mapNotNull { transform(it)?.takeIf { value -> value.isNotBlank() } }
        ?.takeIf { it.isNotEmpty() }
        ?: return null

    return buildString {
        if (prefix.isNotEmpty()) append(prefix)
        append(list.joinToString(separator))
    }
}

@OptIn(ExperimentalContracts::class)
fun String?.isNotNullOrEmpty(): Boolean {
    contract {
        returns(true) implies (this@isNotNullOrEmpty != null)
    }

    return !isNullOrEmpty()
}
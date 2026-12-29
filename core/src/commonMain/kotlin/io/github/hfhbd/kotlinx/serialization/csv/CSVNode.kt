package io.github.hfhbd.kotlinx.serialization.csv

import kotlin.jvm.JvmInline

internal sealed interface CSVNode {
    @JvmInline
    value class Element(val value: String) : CSVNode
    data object NewLine : CSVNode
}

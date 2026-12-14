package com.rinekri.pomskykt.syntax.exprs

import com.rinekri.pomskykt.syntax.Span

/** Unescaped inline regex: `regex '...'`. */
data class Regex(
    val content: String,
    val span: Span,
)

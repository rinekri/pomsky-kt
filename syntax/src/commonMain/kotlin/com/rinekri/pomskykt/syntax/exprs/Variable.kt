package com.rinekri.pomskykt.syntax.exprs

import com.rinekri.pomskykt.syntax.Span

/** Named variable reference. */
data class Variable(
    val name: String,
    val span: Span,
)

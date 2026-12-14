package com.rinekri.pomskykt.syntax.exprs

import com.rinekri.pomskykt.syntax.Span

/** Negated expression: `!expr`. */
data class Negation(
    val rule: Rule,
    val notSpan: Span,
)

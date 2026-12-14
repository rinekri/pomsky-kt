package com.rinekri.pomskykt.syntax.exprs

import com.rinekri.pomskykt.syntax.Span

data class Permutation(
    val rules: List<Rule>,
    val span: Span,
)

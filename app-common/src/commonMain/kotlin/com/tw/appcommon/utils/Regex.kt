package com.tw.appcommon.utils


enum class RiskType {
  LOWEST,
  LOW,
  MEDIUM,
  DANGEROUS
}

data class SpecialCharacterType(
  val riskType: RiskType,
  val character: Char
)

// English
const val REGEX_ENGLISH_ONLY = """^[a-zA-Z]+$"""
const val REGEX_ENGLISH_LOWER_ONLY = """^[a-z]+$"""
const val REGEX_ENGLISH_UPPER_ONLY = """^[A-Z]+$"""
const val REGEX_ENGLISH_SPACE = """^[a-zA-Z ]+$"""
const val REGEX_ENGLISH_TAB = """^[a-zA-Z\t]+$"""
const val REGEX_ENGLISH_NUMBER = """^[a-zA-Z0-9]+$"""

// Thai
const val REGEX_THAI_ONLY = """^[\u0E01-\u0E3A\u0E40-\u0E4E]+$"""
const val REGEX_THAI_TH_NUMBER = """^[\u0E01-\u0E3A\u0E40-\u0E4E\u0E50-\u0E59]+$"""
const val REGEX_THAI_SPACE = """^[\u0E01-\u0E3A\u0E40-\u0E4E ]+$"""
const val REGEX_THAI_TAB = """^[\u0E01-\u0E3A\u0E40-\u0E4E\t]+$"""

//Number
const val REGEX_NUMBER_ONLY = """^[0-9]+$"""

// Thai + English + Arabic digits
const val REGEX_THAI_ENGLISH_NUMBER = """^[\u0E01-\u0E3A\u0E40-\u0E4Ea-zA-Z0-9 ]+$"""

// Email
const val REGEX_EMAIL = """^[a-zA-Z0-9_+'-]+(?:\.[a-zA-Z0-9_+'-]+)*@(?:[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?\.)+[a-zA-Z]{2,63}$"""

//Validation
const val REGEX_HAS_ENGLISH_UPPER = """[A-Z]"""
const val REGEX_HAS_ENGLISH_LOWER = """[a-z]"""
const val REGEX_HAS_NUMBER = """[0-9]"""


private val allowSpecial = listOf<SpecialCharacterType>(
  /** hyphen */
  SpecialCharacterType(RiskType.LOWEST, '-'),
  /** LOWEST - underscore */
  SpecialCharacterType(RiskType.LOWEST, '_'),
  /** LOWEST - dot */
  SpecialCharacterType(RiskType.LOWEST, '.'),
  /** LOWEST - tilde */
  SpecialCharacterType(RiskType.LOWEST, '~'),


  /** LOW - at sign */
  SpecialCharacterType(RiskType.LOW, '@'),
  /** LOW - plus sign */
  SpecialCharacterType(RiskType.LOW, '+'),
  /** LOW - exclamation mark */
  SpecialCharacterType(RiskType.LOW, '!'),
  /** LOW - asterisk */
  SpecialCharacterType(RiskType.LOW, '*'),
  /** LOW - number sign */
  SpecialCharacterType(RiskType.LOW, '#'),
  /** LOW - dollar sign */
  SpecialCharacterType(RiskType.LOW, '$'),
  /** LOW - percent sign */
  SpecialCharacterType(RiskType.LOW, '%'),


  /** MEDIUM - equals sign */
  SpecialCharacterType(RiskType.MEDIUM, '='),
  /** MEDIUM - ampersand */
  SpecialCharacterType(RiskType.MEDIUM, '&'),
  /** MEDIUM - question mark */
  SpecialCharacterType(RiskType.MEDIUM, '?'),
  /** MEDIUM - colon */
  SpecialCharacterType(RiskType.MEDIUM, ':'),
  /** MEDIUM - comma */
  SpecialCharacterType(RiskType.MEDIUM, ','),
  /** MEDIUM - semicolon */
  SpecialCharacterType(RiskType.MEDIUM, ';'),
  /** MEDIUM - left square bracket */
  SpecialCharacterType(RiskType.MEDIUM, '['),
  /** MEDIUM - right square bracket */
  SpecialCharacterType(RiskType.MEDIUM, ']'),
  /** MEDIUM - left curly brace */
  SpecialCharacterType(RiskType.MEDIUM, '{'),
  /** MEDIUM - right curly brace */
  SpecialCharacterType(RiskType.MEDIUM, '}'),
  /** MEDIUM - left parenthesis */
  SpecialCharacterType(RiskType.MEDIUM, '('),
  /** MEDIUM - right parenthesis */
  SpecialCharacterType(RiskType.MEDIUM, ')'),


  /** DANGEROUS - single quote */
  SpecialCharacterType(RiskType.DANGEROUS, '\''),
  /** DANGEROUS - double quote */
  SpecialCharacterType(RiskType.DANGEROUS, '\"'),
  /** DANGEROUS - backslash */
  SpecialCharacterType(RiskType.DANGEROUS, '\\'),
  /** DANGEROUS - slash */
  SpecialCharacterType(RiskType.DANGEROUS, '/'),
  /** DANGEROUS - backtick */
  SpecialCharacterType(RiskType.DANGEROUS, '`'),
)

fun getAllowSpecialCharacter(risk: RiskType = RiskType.LOW): List<Char> = allowSpecial.filter { it.riskType.ordinal <= risk.ordinal }.map { it.character }

fun String.isAllowedSpecial(list: List<Char> = getAllowSpecialCharacter()): Boolean {
  return all { char ->
    when {
      char.isLetterOrDigit() -> true
      char.category == CharCategory.NON_SPACING_MARK -> true
      char.category == CharCategory.COMBINING_SPACING_MARK -> true
      else -> char in list
    }
  }
}


fun String.hasSpecialCharacter(list: List<Char> = getAllowSpecialCharacter()): Boolean = list.any { it in this }

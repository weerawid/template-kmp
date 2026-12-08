package com.tw.appcommon.utils.extensions

inline fun <reified T: Enum<T>> String.mapEnumValue(): T? {
	return enumValues<T>().firstOrNull { it.name.equals(this, ignoreCase = true) }
}

fun String.toCamelCase(): String {
	return this.split(" ", "_", "-")
		.mapIndexed { index, s ->
			if (index == 0) s.lowercase()
			else s.replaceFirstChar { it.uppercase() }
		}
		.joinToString("")
		.replaceFirstChar { it.lowercase() }
}

fun String.toSnakeCase(): String {
	return this.split(" ", "_", "-")
		.joinToString("_") { it.lowercase() }
		.replace(Regex("([a-z])([A-Z])"), "$1_$2")
		.lowercase()
}

fun String.toPascalCase(): String {
	return this.split(" ", "_", "-")
		.joinToString("") { it.replaceFirstChar { char -> char.uppercase() } }
}

fun String.toPascalCaseWithSpace(): String {
	return this.split(" ", "_", "-")
		.joinToString(" ") { it.replaceFirstChar { char -> char.uppercase() } }
}

fun String.toKebabCase(): String {
	return this.split(" ", "_", "-")
		.joinToString("-") { it.lowercase() }
		.replace(Regex("([a-z])([A-Z])"), "$1-$2")
		.lowercase()
}
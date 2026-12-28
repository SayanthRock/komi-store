package zed.rainxch.core.domain.utils

fun packageSearchQueries(
    appLabel: String,
    packageName: String,
): List<String> {
    val queries = linkedSetOf<String>()
    appLabel.trim().takeIf { it.isNotEmpty() }?.let { queries += it }
    val parts = packageName.trim().lowercase().split('.').filter { it.isNotEmpty() }
    if (parts.size >= 2) {
        queries += "${parts[parts.size - 2]}/${parts.last()}"
        queries += parts.last()
    }
    return queries.toList()
}

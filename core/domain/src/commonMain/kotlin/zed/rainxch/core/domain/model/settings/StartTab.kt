package zed.rainxch.core.domain.model.settings

enum class StartTab {
    EXPLORE,
    CHARTS,
    SEARCH,
    LIBRARY,
    PROFILE,
    ;

    companion object {
        fun fromName(name: String?): StartTab = entries.firstOrNull { it.name == name } ?: EXPLORE
    }
}

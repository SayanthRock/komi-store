package zed.rainxch.core.domain.model.transfer

import kotlinx.serialization.Serializable

@Serializable
data class ExportedFavourite(
    val repoId: Long,
    val repoName: String,
    val repoOwner: String,
    val repoOwnerAvatarUrl: String = "",
    val repoDescription: String? = null,
    val primaryLanguage: String? = null,
    val repoUrl: String,
    val latestVersion: String? = null,
    val latestReleaseUrl: String? = null,
    val addedAt: Long = 0L,
)

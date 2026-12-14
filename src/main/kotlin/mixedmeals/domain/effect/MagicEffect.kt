package mixedmeals.domain.effect

data class MagicEffect(
    val effectId: String,
    val duration: Duration,
    val amplifier: Amplifier
)
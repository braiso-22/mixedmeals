package wok.domain

import com.github.braiso22.mixedmeals.wok.domain.effect.Amplifier
import com.github.braiso22.mixedmeals.wok.domain.effect.Duration
import com.github.braiso22.mixedmeals.wok.domain.effect.MagicEffect

val regenerationEffect = MagicEffect(
    effectId = "regeneration",
    duration = Duration(10),
    amplifier = Amplifier(2),
)

val nightVisionEffect = MagicEffect(
    effectId = "night-vision",
    duration = Duration(10),
    amplifier = Amplifier(2),
)
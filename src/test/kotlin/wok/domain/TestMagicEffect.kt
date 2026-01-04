package wok.domain

import com.github.braiso22.mixedmeals.wok.domain.effect.Amplifier
import com.github.braiso22.mixedmeals.wok.domain.effect.Duration
import com.github.braiso22.mixedmeals.wok.domain.effect.MagicEffect
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class TestMagicEffect {
    @Test
    fun `Duration can't be negative`() {
        // act - assert
        assertThrows<IllegalArgumentException> {
            MagicEffect(
                effectId = "night-vision",
                duration = Duration(-1),
                amplifier = Amplifier(2)
            )
        }
    }

    @Test
    fun `Duration can be 0`() {
        // doesnt throw
        MagicEffect(
            effectId = "night-vision",
            duration = Duration(0),
            amplifier = Amplifier(2)
        )
    }

    @Test
    fun `Duration and Amplifier can be positive`() {
        // doesnt throw
        MagicEffect(
            effectId = "night-vision",
            duration = Duration(120),
            amplifier = Amplifier(2)
        )
    }

    @Test
    fun `Amplifier can't be negative`() {
        // act - assert
        assertThrows<IllegalArgumentException> {
            MagicEffect(
                effectId = "night-vision",
                duration = Duration(1),
                amplifier = Amplifier(-2)
            )
        }
    }

    @Test
    fun `Duration can't be 0`() {
        assertThrows<IllegalArgumentException> {

            MagicEffect(
                effectId = "night-vision",
                duration = Duration(10),
                amplifier = Amplifier(0)
            )
        }
    }
}
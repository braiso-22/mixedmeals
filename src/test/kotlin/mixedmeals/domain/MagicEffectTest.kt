package mixedmeals.domain

//? if fabric {
import mixedmeals.domain.effect.Amplifier
import mixedmeals.domain.effect.Duration
import mixedmeals.domain.effect.MagicEffect
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class MagicEffectTest {
    @Test
    fun `Duration cannot be negative`() {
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
    fun `Amplifier cannot be negative`() {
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
    fun `Duration cannot be 0`() {
        assertThrows<IllegalArgumentException> {

            MagicEffect(
                effectId = "night-vision",
                duration = Duration(10),
                amplifier = Amplifier(0)
            )
        }
    }
}
//?}

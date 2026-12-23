package com.glasscam.app

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.IndicationNodeFactory
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.node.DelegatableNode
import androidx.compose.ui.node.DrawModifierNode
import kotlinx.coroutines.launch

/** Efek membal untuk semua tombol yang memakai clickable. */
object PressScale : IndicationNodeFactory {
    override fun create(interactionSource: InteractionSource): DelegatableNode = PressNode(interactionSource)
    override fun equals(other: Any?) = other === this
    override fun hashCode() = 1
}

private class PressNode(private val source: InteractionSource) : Modifier.Node(), DrawModifierNode {
    private val amount = Animatable(1f)

    override fun onAttach() {
        coroutineScope.launch {
            source.interactions.collect {
                val target = if (it is PressInteraction.Press) .86f else 1f
                launch { amount.animateTo(target, spring(dampingRatio = .55f, stiffness = 600f)) }
            }
        }
    }

    override fun ContentDrawScope.draw() {
        scale(amount.value) { this@draw.drawContent() }
    }
}

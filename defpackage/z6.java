package defpackage;

import androidx.compose.animation.core.AnimationEndReason;

/* JADX INFO: loaded from: classes.dex */
public final class z6 {
    public final c7 a;
    public final AnimationEndReason b;

    public z6(c7 c7Var, AnimationEndReason animationEndReason) {
        this.a = c7Var;
        this.b = animationEndReason;
    }

    public final String toString() {
        return "AnimationResult(endReason=" + this.b + ", endState=" + this.a + ')';
    }
}

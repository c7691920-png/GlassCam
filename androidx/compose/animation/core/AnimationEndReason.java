package androidx.compose.animation.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationEndReason {
    public static final AnimationEndReason d;
    public static final AnimationEndReason e;
    public static final /* synthetic */ AnimationEndReason[] f;

    static {
        AnimationEndReason animationEndReason = new AnimationEndReason("BoundReached", 0);
        d = animationEndReason;
        AnimationEndReason animationEndReason2 = new AnimationEndReason("Finished", 1);
        e = animationEndReason2;
        f = new AnimationEndReason[]{animationEndReason, animationEndReason2};
    }

    public static AnimationEndReason valueOf(String str) {
        return (AnimationEndReason) Enum.valueOf(AnimationEndReason.class, str);
    }

    public static AnimationEndReason[] values() {
        return (AnimationEndReason[]) f.clone();
    }
}

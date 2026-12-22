package androidx.compose.ui.input.pointer.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class VelocityTracker1D$Strategy {
    public static final VelocityTracker1D$Strategy d;
    public static final /* synthetic */ VelocityTracker1D$Strategy[] e;

    static {
        VelocityTracker1D$Strategy velocityTracker1D$Strategy = new VelocityTracker1D$Strategy("Lsq2", 0);
        d = velocityTracker1D$Strategy;
        e = new VelocityTracker1D$Strategy[]{velocityTracker1D$Strategy, new VelocityTracker1D$Strategy("Impulse", 1)};
    }

    public static VelocityTracker1D$Strategy valueOf(String str) {
        return (VelocityTracker1D$Strategy) Enum.valueOf(VelocityTracker1D$Strategy.class, str);
    }

    public static VelocityTracker1D$Strategy[] values() {
        return (VelocityTracker1D$Strategy[]) e.clone();
    }
}

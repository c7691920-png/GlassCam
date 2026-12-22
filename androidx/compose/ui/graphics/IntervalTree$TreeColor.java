package androidx.compose.ui.graphics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class IntervalTree$TreeColor {
    public static final /* synthetic */ IntervalTree$TreeColor[] d = {new IntervalTree$TreeColor("Red", 0), new IntervalTree$TreeColor("Black", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    IntervalTree$TreeColor EF5;

    public static IntervalTree$TreeColor valueOf(String str) {
        return (IntervalTree$TreeColor) Enum.valueOf(IntervalTree$TreeColor.class, str);
    }

    public static IntervalTree$TreeColor[] values() {
        return (IntervalTree$TreeColor[]) d.clone();
    }
}

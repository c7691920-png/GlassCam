package androidx.compose.ui.unit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutDirection {
    public static final LayoutDirection d;
    public static final LayoutDirection e;
    public static final /* synthetic */ LayoutDirection[] f;

    static {
        LayoutDirection layoutDirection = new LayoutDirection("Ltr", 0);
        d = layoutDirection;
        LayoutDirection layoutDirection2 = new LayoutDirection("Rtl", 1);
        e = layoutDirection2;
        f = new LayoutDirection[]{layoutDirection, layoutDirection2};
    }

    public static LayoutDirection valueOf(String str) {
        return (LayoutDirection) Enum.valueOf(LayoutDirection.class, str);
    }

    public static LayoutDirection[] values() {
        return (LayoutDirection[]) f.clone();
    }
}

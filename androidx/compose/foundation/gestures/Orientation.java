package androidx.compose.foundation.gestures;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Orientation {
    public static final Orientation d;
    public static final Orientation e;
    public static final /* synthetic */ Orientation[] f;

    static {
        Orientation orientation = new Orientation("Vertical", 0);
        d = orientation;
        Orientation orientation2 = new Orientation("Horizontal", 1);
        e = orientation2;
        f = new Orientation[]{orientation, orientation2};
    }

    public static Orientation valueOf(String str) {
        return (Orientation) Enum.valueOf(Orientation.class, str);
    }

    public static Orientation[] values() {
        return (Orientation[]) f.clone();
    }
}

package kotlin;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DeprecationLevel {
    public static final DeprecationLevel d;
    public static final /* synthetic */ DeprecationLevel[] e;

    static {
        DeprecationLevel deprecationLevel = new DeprecationLevel("WARNING", 0);
        d = deprecationLevel;
        e = new DeprecationLevel[]{deprecationLevel, new DeprecationLevel("ERROR", 1), new DeprecationLevel("HIDDEN", 2)};
    }

    public static DeprecationLevel valueOf(String str) {
        return (DeprecationLevel) Enum.valueOf(DeprecationLevel.class, str);
    }

    public static DeprecationLevel[] values() {
        return (DeprecationLevel[]) e.clone();
    }
}

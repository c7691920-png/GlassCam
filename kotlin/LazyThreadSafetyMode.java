package kotlin;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LazyThreadSafetyMode {
    public static final /* synthetic */ LazyThreadSafetyMode[] d = {new LazyThreadSafetyMode("SYNCHRONIZED", 0), new LazyThreadSafetyMode("PUBLICATION", 1), new LazyThreadSafetyMode("NONE", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    LazyThreadSafetyMode EF5;

    public static LazyThreadSafetyMode valueOf(String str) {
        return (LazyThreadSafetyMode) Enum.valueOf(LazyThreadSafetyMode.class, str);
    }

    public static LazyThreadSafetyMode[] values() {
        return (LazyThreadSafetyMode[]) d.clone();
    }
}

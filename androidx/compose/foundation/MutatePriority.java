package androidx.compose.foundation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class MutatePriority {
    public static final MutatePriority d;
    public static final MutatePriority e;
    public static final /* synthetic */ MutatePriority[] f;

    static {
        MutatePriority mutatePriority = new MutatePriority("Default", 0);
        d = mutatePriority;
        MutatePriority mutatePriority2 = new MutatePriority("UserInput", 1);
        e = mutatePriority2;
        f = new MutatePriority[]{mutatePriority, mutatePriority2, new MutatePriority("PreventUserInput", 2)};
    }

    public static MutatePriority valueOf(String str) {
        return (MutatePriority) Enum.valueOf(MutatePriority.class, str);
    }

    public static MutatePriority[] values() {
        return (MutatePriority[]) f.clone();
    }
}

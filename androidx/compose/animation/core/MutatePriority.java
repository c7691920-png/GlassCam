package androidx.compose.animation.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class MutatePriority {
    public static final MutatePriority d;
    public static final /* synthetic */ MutatePriority[] e;

    static {
        MutatePriority mutatePriority = new MutatePriority("Default", 0);
        d = mutatePriority;
        e = new MutatePriority[]{mutatePriority, new MutatePriority("UserInput", 1), new MutatePriority("PreventUserInput", 2)};
    }

    public static MutatePriority valueOf(String str) {
        return (MutatePriority) Enum.valueOf(MutatePriority.class, str);
    }

    public static MutatePriority[] values() {
        return (MutatePriority[]) e.clone();
    }
}

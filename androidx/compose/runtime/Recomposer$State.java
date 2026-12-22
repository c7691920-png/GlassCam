package androidx.compose.runtime;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Recomposer$State {
    public static final Recomposer$State d;
    public static final Recomposer$State e;
    public static final Recomposer$State f;
    public static final Recomposer$State g;
    public static final Recomposer$State h;
    public static final Recomposer$State i;
    public static final /* synthetic */ Recomposer$State[] j;

    static {
        Recomposer$State recomposer$State = new Recomposer$State("ShutDown", 0);
        d = recomposer$State;
        Recomposer$State recomposer$State2 = new Recomposer$State("ShuttingDown", 1);
        e = recomposer$State2;
        Recomposer$State recomposer$State3 = new Recomposer$State("Inactive", 2);
        f = recomposer$State3;
        Recomposer$State recomposer$State4 = new Recomposer$State("InactivePendingWork", 3);
        g = recomposer$State4;
        Recomposer$State recomposer$State5 = new Recomposer$State("Idle", 4);
        h = recomposer$State5;
        Recomposer$State recomposer$State6 = new Recomposer$State("PendingWork", 5);
        i = recomposer$State6;
        j = new Recomposer$State[]{recomposer$State, recomposer$State2, recomposer$State3, recomposer$State4, recomposer$State5, recomposer$State6};
    }

    public static Recomposer$State valueOf(String str) {
        return (Recomposer$State) Enum.valueOf(Recomposer$State.class, str);
    }

    public static Recomposer$State[] values() {
        return (Recomposer$State[]) j.clone();
    }
}

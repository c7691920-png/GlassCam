package androidx.compose.animation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class EnterExitState {
    public static final EnterExitState d;
    public static final EnterExitState e;
    public static final EnterExitState f;
    public static final /* synthetic */ EnterExitState[] g;

    static {
        EnterExitState enterExitState = new EnterExitState("PreEnter", 0);
        d = enterExitState;
        EnterExitState enterExitState2 = new EnterExitState("Visible", 1);
        e = enterExitState2;
        EnterExitState enterExitState3 = new EnterExitState("PostExit", 2);
        f = enterExitState3;
        g = new EnterExitState[]{enterExitState, enterExitState2, enterExitState3};
    }

    public static EnterExitState valueOf(String str) {
        return (EnterExitState) Enum.valueOf(EnterExitState.class, str);
    }

    public static EnterExitState[] values() {
        return (EnterExitState[]) g.clone();
    }
}

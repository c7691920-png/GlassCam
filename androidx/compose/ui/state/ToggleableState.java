package androidx.compose.ui.state;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ToggleableState {
    public static final ToggleableState d;
    public static final ToggleableState e;
    public static final /* synthetic */ ToggleableState[] f;

    static {
        ToggleableState toggleableState = new ToggleableState("On", 0);
        d = toggleableState;
        ToggleableState toggleableState2 = new ToggleableState("Off", 1);
        e = toggleableState2;
        f = new ToggleableState[]{toggleableState, toggleableState2, new ToggleableState("Indeterminate", 2)};
    }

    public static ToggleableState valueOf(String str) {
        return (ToggleableState) Enum.valueOf(ToggleableState.class, str);
    }

    public static ToggleableState[] values() {
        return (ToggleableState[]) f.clone();
    }
}

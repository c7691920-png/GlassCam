package androidx.compose.ui.input.pointer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class PointerInteropFilter$DispatchToViewState {
    public static final PointerInteropFilter$DispatchToViewState d;
    public static final PointerInteropFilter$DispatchToViewState e;
    public static final PointerInteropFilter$DispatchToViewState f;
    public static final /* synthetic */ PointerInteropFilter$DispatchToViewState[] g;

    static {
        PointerInteropFilter$DispatchToViewState pointerInteropFilter$DispatchToViewState = new PointerInteropFilter$DispatchToViewState("Unknown", 0);
        d = pointerInteropFilter$DispatchToViewState;
        PointerInteropFilter$DispatchToViewState pointerInteropFilter$DispatchToViewState2 = new PointerInteropFilter$DispatchToViewState("Dispatching", 1);
        e = pointerInteropFilter$DispatchToViewState2;
        PointerInteropFilter$DispatchToViewState pointerInteropFilter$DispatchToViewState3 = new PointerInteropFilter$DispatchToViewState("NotDispatching", 2);
        f = pointerInteropFilter$DispatchToViewState3;
        g = new PointerInteropFilter$DispatchToViewState[]{pointerInteropFilter$DispatchToViewState, pointerInteropFilter$DispatchToViewState2, pointerInteropFilter$DispatchToViewState3};
    }

    public static PointerInteropFilter$DispatchToViewState valueOf(String str) {
        return (PointerInteropFilter$DispatchToViewState) Enum.valueOf(PointerInteropFilter$DispatchToViewState.class, str);
    }

    public static PointerInteropFilter$DispatchToViewState[] values() {
        return (PointerInteropFilter$DispatchToViewState[]) g.clone();
    }
}

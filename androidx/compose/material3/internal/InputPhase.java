package androidx.compose.material3.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class InputPhase {
    public static final /* synthetic */ InputPhase[] d = {new InputPhase("Focused", 0), new InputPhase("UnfocusedEmpty", 1), new InputPhase("UnfocusedNotEmpty", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    InputPhase EF5;

    public static InputPhase valueOf(String str) {
        return (InputPhase) Enum.valueOf(InputPhase.class, str);
    }

    public static InputPhase[] values() {
        return (InputPhase[]) d.clone();
    }
}

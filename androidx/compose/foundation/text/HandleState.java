package androidx.compose.foundation.text;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class HandleState {
    public static final /* synthetic */ HandleState[] d = {new HandleState("None", 0), new HandleState("Selection", 1), new HandleState("Cursor", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    HandleState EF5;

    public static HandleState valueOf(String str) {
        return (HandleState) Enum.valueOf(HandleState.class, str);
    }

    public static HandleState[] values() {
        return (HandleState[]) d.clone();
    }
}

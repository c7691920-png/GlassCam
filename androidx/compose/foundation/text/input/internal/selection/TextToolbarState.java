package androidx.compose.foundation.text.input.internal.selection;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class TextToolbarState {
    public static final /* synthetic */ TextToolbarState[] d = {new TextToolbarState("None", 0), new TextToolbarState("Cursor", 1), new TextToolbarState("Selection", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    TextToolbarState EF5;

    public static TextToolbarState valueOf(String str) {
        return (TextToolbarState) Enum.valueOf(TextToolbarState.class, str);
    }

    public static TextToolbarState[] values() {
        return (TextToolbarState[]) d.clone();
    }
}

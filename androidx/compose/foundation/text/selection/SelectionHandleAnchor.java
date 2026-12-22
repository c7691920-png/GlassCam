package androidx.compose.foundation.text.selection;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SelectionHandleAnchor {
    public static final /* synthetic */ SelectionHandleAnchor[] d = {new SelectionHandleAnchor("Left", 0), new SelectionHandleAnchor("Middle", 1), new SelectionHandleAnchor("Right", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    SelectionHandleAnchor EF5;

    public static SelectionHandleAnchor valueOf(String str) {
        return (SelectionHandleAnchor) Enum.valueOf(SelectionHandleAnchor.class, str);
    }

    public static SelectionHandleAnchor[] values() {
        return (SelectionHandleAnchor[]) d.clone();
    }
}

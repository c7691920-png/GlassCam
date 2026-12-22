package androidx.compose.foundation.text;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class TextContextMenuItems {
    public static final /* synthetic */ TextContextMenuItems[] d = {new TextContextMenuItems("Cut", 0), new TextContextMenuItems("Copy", 1), new TextContextMenuItems("Paste", 2), new TextContextMenuItems("SelectAll", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    TextContextMenuItems EF5;

    public static TextContextMenuItems valueOf(String str) {
        return (TextContextMenuItems) Enum.valueOf(TextContextMenuItems.class, str);
    }

    public static TextContextMenuItems[] values() {
        return (TextContextMenuItems[]) d.clone();
    }
}

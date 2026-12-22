package androidx.compose.foundation.text;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Handle {
    public static final /* synthetic */ Handle[] d = {new Handle("Cursor", 0), new Handle("SelectionStart", 1), new Handle("SelectionEnd", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    Handle EF5;

    public static Handle valueOf(String str) {
        return (Handle) Enum.valueOf(Handle.class, str);
    }

    public static Handle[] values() {
        return (Handle[]) d.clone();
    }
}

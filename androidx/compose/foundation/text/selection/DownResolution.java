package androidx.compose.foundation.text.selection;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class DownResolution {
    public static final /* synthetic */ DownResolution[] d = {new DownResolution("Up", 0), new DownResolution("Drag", 1), new DownResolution("Timeout", 2), new DownResolution("Cancel", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    DownResolution EF5;

    public static DownResolution valueOf(String str) {
        return (DownResolution) Enum.valueOf(DownResolution.class, str);
    }

    public static DownResolution[] values() {
        return (DownResolution[]) d.clone();
    }
}

package androidx.compose.foundation.text.selection;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CrossStatus {
    public static final /* synthetic */ CrossStatus[] d = {new CrossStatus("CROSSED", 0), new CrossStatus("NOT_CROSSED", 1), new CrossStatus("COLLAPSED", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    CrossStatus EF5;

    public static CrossStatus valueOf(String str) {
        return (CrossStatus) Enum.valueOf(CrossStatus.class, str);
    }

    public static CrossStatus[] values() {
        return (CrossStatus[]) d.clone();
    }
}

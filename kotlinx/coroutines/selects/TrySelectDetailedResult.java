package kotlinx.coroutines.selects;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class TrySelectDetailedResult {
    public static final /* synthetic */ TrySelectDetailedResult[] d = {new TrySelectDetailedResult("SUCCESSFUL", 0), new TrySelectDetailedResult("REREGISTER", 1), new TrySelectDetailedResult("CANCELLED", 2), new TrySelectDetailedResult("ALREADY_SELECTED", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    TrySelectDetailedResult EF5;

    public static TrySelectDetailedResult valueOf(String str) {
        return (TrySelectDetailedResult) Enum.valueOf(TrySelectDetailedResult.class, str);
    }

    public static TrySelectDetailedResult[] values() {
        return (TrySelectDetailedResult[]) d.clone();
    }
}

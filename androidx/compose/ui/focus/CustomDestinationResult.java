package androidx.compose.ui.focus;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CustomDestinationResult {
    public static final CustomDestinationResult d;
    public static final CustomDestinationResult e;
    public static final CustomDestinationResult f;
    public static final CustomDestinationResult g;
    public static final /* synthetic */ CustomDestinationResult[] h;

    static {
        CustomDestinationResult customDestinationResult = new CustomDestinationResult("None", 0);
        d = customDestinationResult;
        CustomDestinationResult customDestinationResult2 = new CustomDestinationResult("Cancelled", 1);
        e = customDestinationResult2;
        CustomDestinationResult customDestinationResult3 = new CustomDestinationResult("Redirected", 2);
        f = customDestinationResult3;
        CustomDestinationResult customDestinationResult4 = new CustomDestinationResult("RedirectCancelled", 3);
        g = customDestinationResult4;
        h = new CustomDestinationResult[]{customDestinationResult, customDestinationResult2, customDestinationResult3, customDestinationResult4};
    }

    public static CustomDestinationResult valueOf(String str) {
        return (CustomDestinationResult) Enum.valueOf(CustomDestinationResult.class, str);
    }

    public static CustomDestinationResult[] values() {
        return (CustomDestinationResult[]) h.clone();
    }
}

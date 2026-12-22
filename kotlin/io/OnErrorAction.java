package kotlin.io;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class OnErrorAction {
    public static final /* synthetic */ OnErrorAction[] d = {new OnErrorAction("SKIP", 0), new OnErrorAction("TERMINATE", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    OnErrorAction EF5;

    public static OnErrorAction valueOf(String str) {
        return (OnErrorAction) Enum.valueOf(OnErrorAction.class, str);
    }

    public static OnErrorAction[] values() {
        return (OnErrorAction[]) d.clone();
    }
}

package androidx.compose.foundation.layout;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class IntrinsicSize {
    public static final /* synthetic */ IntrinsicSize[] d = {new IntrinsicSize("Min", 0), new IntrinsicSize("Max", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    IntrinsicSize EF5;

    public static IntrinsicSize valueOf(String str) {
        return (IntrinsicSize) Enum.valueOf(IntrinsicSize.class, str);
    }

    public static IntrinsicSize[] values() {
        return (IntrinsicSize[]) d.clone();
    }
}

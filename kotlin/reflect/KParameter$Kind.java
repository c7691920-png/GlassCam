package kotlin.reflect;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class KParameter$Kind {
    public static final /* synthetic */ KParameter$Kind[] d = {new KParameter$Kind("INSTANCE", 0), new KParameter$Kind("EXTENSION_RECEIVER", 1), new KParameter$Kind("VALUE", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    KParameter$Kind EF5;

    public static KParameter$Kind valueOf(String str) {
        return (KParameter$Kind) Enum.valueOf(KParameter$Kind.class, str);
    }

    public static KParameter$Kind[] values() {
        return (KParameter$Kind[]) d.clone();
    }
}

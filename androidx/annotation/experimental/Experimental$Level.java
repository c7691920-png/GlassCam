package androidx.annotation.experimental;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Experimental$Level {
    public static final /* synthetic */ Experimental$Level[] d = {new Experimental$Level("WARNING", 0), new Experimental$Level("ERROR", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    Experimental$Level EF5;

    public static Experimental$Level valueOf(String str) {
        return (Experimental$Level) Enum.valueOf(Experimental$Level.class, str);
    }

    public static Experimental$Level[] values() {
        return (Experimental$Level[]) d.clone();
    }
}

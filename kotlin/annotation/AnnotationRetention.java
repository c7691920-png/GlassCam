package kotlin.annotation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AnnotationRetention {
    public static final /* synthetic */ AnnotationRetention[] d = {new AnnotationRetention("SOURCE", 0), new AnnotationRetention("BINARY", 1), new AnnotationRetention("RUNTIME", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    AnnotationRetention EF5;

    public static AnnotationRetention valueOf(String str) {
        return (AnnotationRetention) Enum.valueOf(AnnotationRetention.class, str);
    }

    public static AnnotationRetention[] values() {
        return (AnnotationRetention[]) d.clone();
    }
}

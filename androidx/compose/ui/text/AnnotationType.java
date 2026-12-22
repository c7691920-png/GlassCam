package androidx.compose.ui.text;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class AnnotationType {
    public static final AnnotationType d;
    public static final AnnotationType e;
    public static final AnnotationType f;
    public static final AnnotationType g;
    public static final AnnotationType h;
    public static final AnnotationType i;
    public static final AnnotationType j;
    public static final /* synthetic */ AnnotationType[] k;

    static {
        AnnotationType annotationType = new AnnotationType("Paragraph", 0);
        d = annotationType;
        AnnotationType annotationType2 = new AnnotationType("Span", 1);
        e = annotationType2;
        AnnotationType annotationType3 = new AnnotationType("VerbatimTts", 2);
        f = annotationType3;
        AnnotationType annotationType4 = new AnnotationType("Url", 3);
        g = annotationType4;
        AnnotationType annotationType5 = new AnnotationType("Link", 4);
        h = annotationType5;
        AnnotationType annotationType6 = new AnnotationType("Clickable", 5);
        i = annotationType6;
        AnnotationType annotationType7 = new AnnotationType("String", 6);
        j = annotationType7;
        k = new AnnotationType[]{annotationType, annotationType2, annotationType3, annotationType4, annotationType5, annotationType6, annotationType7};
    }

    public static AnnotationType valueOf(String str) {
        return (AnnotationType) Enum.valueOf(AnnotationType.class, str);
    }

    public static AnnotationType[] values() {
        return (AnnotationType[]) k.clone();
    }
}

package androidx.compose.ui.input.pointer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class PointerEventPass {
    public static final PointerEventPass d;
    public static final PointerEventPass e;
    public static final PointerEventPass f;
    public static final /* synthetic */ PointerEventPass[] g;

    static {
        PointerEventPass pointerEventPass = new PointerEventPass("Initial", 0);
        d = pointerEventPass;
        PointerEventPass pointerEventPass2 = new PointerEventPass("Main", 1);
        e = pointerEventPass2;
        PointerEventPass pointerEventPass3 = new PointerEventPass("Final", 2);
        f = pointerEventPass3;
        g = new PointerEventPass[]{pointerEventPass, pointerEventPass2, pointerEventPass3};
    }

    public static PointerEventPass valueOf(String str) {
        return (PointerEventPass) Enum.valueOf(PointerEventPass.class, str);
    }

    public static PointerEventPass[] values() {
        return (PointerEventPass[]) g.clone();
    }
}

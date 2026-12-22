package androidx.compose.foundation.layout;

import defpackage.pk0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final pk0 a(pk0 pk0Var, float f) {
        return pk0Var.h(new PaddingElement(f, f, f, f));
    }

    public static final pk0 b(pk0 pk0Var, float f, float f2) {
        return pk0Var.h(new PaddingElement(f, f2, f, f2));
    }

    public static pk0 c(pk0 pk0Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return b(pk0Var, f, f2);
    }

    public static pk0 d(pk0 pk0Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        return pk0Var.h(new PaddingElement(f, 0, 0, f2));
    }
}

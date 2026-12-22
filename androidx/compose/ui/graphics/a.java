package androidx.compose.ui.graphics;

import defpackage.ex;
import defpackage.g30;
import defpackage.pk0;
import defpackage.rc1;
import defpackage.t31;
import defpackage.yi0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final pk0 a(ex exVar) {
        return new BlockGraphicsLayerElement(exVar);
    }

    public static pk0 b(pk0 pk0Var, float f, float f2, float f3, t31 t31Var, boolean z, int i) {
        float f4 = (i & 1) != 0 ? 1.0f : f;
        float f5 = (i & 2) != 0 ? 1.0f : f2;
        float f6 = (i & 256) != 0 ? 0.0f : f3;
        long j = rc1.a;
        t31 t31Var2 = (i & 2048) != 0 ? yi0.f : t31Var;
        boolean z2 = (i & 4096) != 0 ? false : z;
        long j2 = g30.a;
        return pk0Var.h(new GraphicsLayerElement(f4, f5, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f6, 8.0f, j, t31Var2, z2, null, j2, j2, 0));
    }
}

package androidx.compose.foundation;

import defpackage.ny0;
import defpackage.ol0;
import defpackage.pk0;
import defpackage.t31;
import defpackage.ta;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static pk0 a(ta taVar, ny0 ny0Var) {
        return new BackgroundElement(0L, taVar, 1.0f, ny0Var, 1);
    }

    public static final pk0 b(pk0 pk0Var, long j, t31 t31Var) {
        return pk0Var.h(new BackgroundElement(j, null, 1.0f, t31Var, 2));
    }

    public static pk0 d(pk0 pk0Var, ol0 ol0Var) {
        return pk0Var.h(new HoverableElement(ol0Var));
    }
}

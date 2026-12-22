package androidx.compose.foundation;

import defpackage.a50;
import defpackage.ck;
import defpackage.d81;
import defpackage.f60;
import defpackage.ol0;
import defpackage.pk0;
import defpackage.v6;
import defpackage.w40;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final d81 a = new d81(ck.s);

    public static final pk0 a(pk0 pk0Var, ol0 ol0Var, w40 w40Var) {
        if (w40Var == null) {
            return pk0Var;
        }
        return w40Var instanceof a50 ? pk0Var.h(new IndicationModifierElement(ol0Var, (a50) w40Var)) : f60.m(pk0Var, new v6(2, w40Var, ol0Var));
    }
}

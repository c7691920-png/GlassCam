package defpackage;

import androidx.compose.runtime.InvalidationResult;

/* JADX INFO: loaded from: classes.dex */
public final class iv0 {
    public int a;
    public yj b;
    public j2 c;
    public gx d;
    public int e;
    public ul0 f;
    public am0 g;

    public iv0(yj yjVar) {
        this.b = yjVar;
    }

    public static boolean a(xn xnVar, am0 am0Var) {
        g60.t(xnVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        d2 d2Var = xnVar.f;
        if (d2Var == null) {
            d2Var = d2.M;
        }
        return !d2Var.b(xnVar.h().f, am0Var.e(xnVar));
    }

    public final boolean b() {
        if (this.b == null) {
            return false;
        }
        j2 j2Var = this.c;
        return j2Var != null ? j2Var.a() : false;
    }

    public final InvalidationResult c(Object obj) {
        InvalidationResult invalidationResultP;
        yj yjVar = this.b;
        return (yjVar == null || (invalidationResultP = yjVar.p(this, obj)) == null) ? InvalidationResult.d : invalidationResultP;
    }

    public final void d() {
        yj yjVar = this.b;
        if (yjVar != null) {
            yjVar.r = true;
        }
        this.b = null;
        this.f = null;
        this.g = null;
    }

    public final void e(boolean z) {
        if (z) {
            this.a |= 32;
        } else {
            this.a &= -33;
        }
    }
}

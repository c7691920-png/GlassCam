package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import defpackage.eo0;
import defpackage.hx;
import defpackage.pk0;
import defpackage.q01;
import defpackage.s70;
import defpackage.sj;
import defpackage.um;

/* JADX INFO: loaded from: classes.dex */
public final class f extends s70 implements hx {
    public final /* synthetic */ q01 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ um g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(q01 q01Var, boolean z, um umVar, boolean z2) {
        super(3);
        this.e = q01Var;
        this.f = z;
        this.g = umVar;
        this.h = z2;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        sj sjVar = (sj) obj2;
        ((Number) obj3).intValue();
        sjVar.U(1478351300);
        q01 q01Var = this.e;
        boolean z = this.f;
        um umVar = this.g;
        boolean z2 = this.h;
        pk0 pk0VarH = eo0.m(new ScrollSemanticsElement(q01Var, z, umVar, z2), q01Var, Orientation.e, z2, z, umVar, q01Var.c, sjVar).h(new ScrollingLayoutElement(q01Var, this.f));
        sjVar.p(false);
        return pk0VarH;
    }
}

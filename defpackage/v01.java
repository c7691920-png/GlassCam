package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class v01 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ p11 j;
    public final /* synthetic */ long k;
    public final /* synthetic */ xv0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v01(p11 p11Var, long j, xv0 xv0Var, hl hlVar) {
        super(2, hlVar);
        this.j = p11Var;
        this.k = j;
        this.l = xv0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((v01) h((hl) obj2, (m11) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        v01 v01Var = new v01(this.j, this.k, this.l, hlVar);
        v01Var.i = obj;
        return v01Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        if (i == 0) {
            k2.B(obj);
            m11 m11Var = (m11) this.i;
            p11 p11Var = this.j;
            float f = p11Var.f(this.k);
            c4 c4Var = new c4(this.l, p11Var, m11Var, 1);
            this.h = 1;
            c71 c71VarO = vi1.O(0.0f, 0.0f, null, 7);
            q7 q7Var = xe1.a;
            Float f2 = new Float(0.0f);
            Float f3 = new Float(f);
            d7 d7Var = new d7(new Float(0.0f).floatValue());
            Object objE = k2.e(new c7(q7Var, f2, d7Var, 56), new oa1(c71VarO, q7Var, f2, f3, d7Var), Long.MIN_VALUE, new k61(c4Var), this);
            if (objE != coroutineSingletons) {
                objE = ie1Var;
            }
            if (objE != coroutineSingletons) {
                objE = ie1Var;
            }
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1Var;
    }
}

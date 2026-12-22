package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class hj extends z81 implements gx {
    public boolean h;
    public int i;
    public /* synthetic */ float j;
    public final /* synthetic */ ij k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj(ij ijVar, hl hlVar) {
        super(2, hlVar);
        this.k = ijVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((hj) h((hl) obj2, Float.valueOf(((Number) obj).floatValue()))).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        hj hjVar = new hj(this.k, hlVar);
        hjVar.j = ((Number) obj).floatValue();
        return hjVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.i;
        if (i == 0) {
            k2.B(obj);
            float f = this.j;
            ij ijVar = this.k;
            Object obj2 = ijVar.a.d.d.get(w11.e);
            if (obj2 == null) {
                obj2 = null;
            }
            gx gxVar = (gx) obj2;
            if (gxVar == null) {
                g60.a0("Required value was null.");
                throw null;
            }
            boolean z2 = ((g01) ijVar.a.d.b(f21.p)).c;
            if (z2) {
                f = -f;
            }
            io0 io0Var = new io0(wk0.a(0.0f, f));
            this.h = z2;
            this.i = 1;
            obj = gxVar.f(io0Var, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            z = z2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = this.h;
            k2.B(obj);
        }
        float fE = io0.e(((io0) obj).a);
        if (z) {
            fE = -fE;
        }
        return new Float(fE);
    }
}

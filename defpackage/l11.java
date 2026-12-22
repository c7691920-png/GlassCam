package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class l11 extends z81 implements gx {
    public p11 h;
    public zv0 i;
    public long j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ p11 m;
    public final /* synthetic */ zv0 n;
    public final /* synthetic */ long o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l11(p11 p11Var, zv0 zv0Var, long j, hl hlVar) {
        super(2, hlVar);
        this.m = p11Var;
        this.n = zv0Var;
        this.o = j;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((l11) h((hl) obj2, (m11) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        l11 l11Var = new l11(this.m, this.n, this.o, hlVar);
        l11Var.l = obj;
        return l11Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) throws Throwable {
        p11 p11Var;
        zv0 zv0Var;
        long j;
        p11 p11Var2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.k;
        Orientation orientation = Orientation.e;
        if (i == 0) {
            k2.B(obj);
            m11 m11Var = (m11) this.l;
            p11Var = this.m;
            k11 k11Var = new k11(p11Var, m11Var);
            um umVar = p11Var.c;
            zv0Var = this.n;
            long j2 = zv0Var.d;
            Orientation orientation2 = p11Var.d;
            long j3 = this.o;
            float fC = p11Var.c(orientation2 == orientation ? cf1.b(j3) : cf1.c(j3));
            this.l = p11Var;
            this.h = p11Var;
            this.i = zv0Var;
            this.j = j2;
            this.k = 1;
            umVar.getClass();
            obj = yi0.H(umVar.b, new tm(fC, umVar, k11Var, null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            j = j2;
            p11Var2 = p11Var;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.j;
            zv0Var = this.i;
            p11Var = this.h;
            p11Var2 = (p11) this.l;
            k2.B(obj);
        }
        float fC2 = p11Var2.c(((Number) obj).floatValue());
        zv0Var.d = p11Var.d == orientation ? cf1.a(j, fC2, 0.0f, 2) : cf1.a(j, 0.0f, fC2, 1);
        return ie1.a;
    }
}

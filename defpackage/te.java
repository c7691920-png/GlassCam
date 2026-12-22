package defpackage;

import java.io.Serializable;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class te implements tu {
    public final /* synthetic */ int d;
    public final /* synthetic */ Serializable e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ te(Serializable serializable, Object obj, Object obj2, Object obj3, int i) {
        this.d = i;
        this.e = serializable;
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    @Override // defpackage.tu
    public final Object b(Object obj, hl hlVar) {
        se seVar;
        te teVar;
        switch (this.d) {
            case 0:
                if (hlVar instanceof se) {
                    seVar = (se) hlVar;
                    int i = seVar.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        seVar.k = i - Integer.MIN_VALUE;
                    } else {
                        seVar = new se(this, hlVar);
                    }
                } else {
                    seVar = new se(this, hlVar);
                }
                Object obj2 = seVar.i;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
                int i2 = seVar.k;
                if (i2 == 0) {
                    k2.B(obj2);
                    r60 r60Var = (r60) ((aw0) this.e).d;
                    if (r60Var != null) {
                        r60Var.a(new af("Child of the scoped flow was cancelled", 0));
                        seVar.g = this;
                        seVar.h = obj;
                        seVar.k = 1;
                        if (r60Var.v(seVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    teVar = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = seVar.h;
                    teVar = seVar.g;
                    k2.B(obj2);
                }
                ((aw0) teVar.e).d = yi0.y((wl) teVar.f, null, CoroutineStart.g, new re((ve) teVar.g, (tu) teVar.h, obj, null), 1);
                return ie1.a;
            default:
                b60 b60Var = (b60) obj;
                boolean z = b60Var instanceof ju0;
                yv0 yv0Var = (yv0) this.g;
                yv0 yv0Var2 = (yv0) this.f;
                yv0 yv0Var3 = (yv0) this.e;
                boolean z2 = true;
                if (z) {
                    yv0Var3.d++;
                } else if ((b60Var instanceof ku0) || (b60Var instanceof iu0)) {
                    yv0Var3.d--;
                } else if (b60Var instanceof a40) {
                    yv0Var2.d++;
                } else if (b60Var instanceof b40) {
                    yv0Var2.d--;
                } else if (b60Var instanceof hv) {
                    yv0Var.d++;
                } else if (b60Var instanceof iv) {
                    yv0Var.d--;
                }
                boolean z3 = false;
                boolean z4 = yv0Var3.d > 0;
                boolean z5 = yv0Var2.d > 0;
                boolean z6 = yv0Var.d > 0;
                om omVar = (om) this.h;
                if (omVar.r != z4) {
                    omVar.r = z4;
                    z3 = true;
                }
                if (omVar.s != z5) {
                    omVar.s = z5;
                    z3 = true;
                }
                if (omVar.t != z6) {
                    omVar.t = z6;
                } else {
                    z2 = z3;
                }
                if (z2) {
                    f60.u(omVar);
                }
                return ie1.a;
        }
    }
}

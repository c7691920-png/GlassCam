package defpackage;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class w91 extends dx0 implements gx {
    public int f;
    public /* synthetic */ Object g;
    public final /* synthetic */ wl h;
    public final /* synthetic */ cg i;
    public final /* synthetic */ h2 j;
    public final /* synthetic */ hu0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w91(wl wlVar, cg cgVar, h2 h2Var, hu0 hu0Var, hl hlVar) {
        super(hlVar);
        this.h = wlVar;
        this.i = cgVar;
        this.j = h2Var;
        this.k = hu0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((w91) h((hl) obj2, (e91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        h2 h2Var = this.j;
        hu0 hu0Var = this.k;
        w91 w91Var = new w91(this.h, this.i, h2Var, hu0Var, hlVar);
        w91Var.g = obj;
        return w91Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        e91 e91Var;
        ot0 ot0Var;
        dg dgVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.f;
        hu0 hu0Var = this.k;
        wl wlVar = this.h;
        if (i != 0) {
            if (i == 1) {
                e91Var = (e91) this.g;
                k2.B(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(obj);
            }
            ot0Var = (ot0) obj;
            if (ot0Var == null) {
                yi0.y(wlVar, null, null, new u91(hu0Var, null), 3);
            } else {
                ot0Var.a();
                yi0.y(wlVar, null, null, new v91(hu0Var, null), 3);
                dgVar = (dg) this.j.f;
                if (dgVar.w) {
                    dgVar.x.a();
                }
            }
            return ie1.a;
        }
        k2.B(obj);
        e91Var = (e91) this.g;
        yi0.y(wlVar, null, null, new s91(hu0Var, null), 3);
        this.g = e91Var;
        this.f = 1;
        obj = na1.b(e91Var, (3 & 1) != 0, PointerEventPass.e, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        ot0 ot0Var2 = (ot0) obj;
        ot0Var2.a();
        dq dqVar = na1.a;
        cg cgVar = this.i;
        if (cgVar != dqVar) {
            yi0.y(wlVar, null, null, new t91(cgVar, hu0Var, ot0Var2, null), 3);
        }
        this.g = null;
        this.f = 2;
        obj = na1.e(e91Var, PointerEventPass.e, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        ot0Var = (ot0) obj;
        if (ot0Var == null) {
            yi0.y(wlVar, null, null, new u91(hu0Var, null), 3);
        } else {
            ot0Var.a();
            yi0.y(wlVar, null, null, new v91(hu0Var, null), 3);
            dgVar = (dg) this.j.f;
            if (dgVar.w) {
                dgVar.x.a();
            }
        }
        return ie1.a;
    }
}

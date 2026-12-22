package defpackage;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ja1 extends dx0 implements gx {
    public int f;
    public /* synthetic */ Object g;
    public final /* synthetic */ wl h;
    public final /* synthetic */ ex i;
    public final /* synthetic */ ex j;
    public final /* synthetic */ aw0 k;
    public final /* synthetic */ hu0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(wl wlVar, ex exVar, ex exVar2, aw0 aw0Var, hu0 hu0Var, hl hlVar) {
        super(hlVar);
        this.h = wlVar;
        this.i = exVar;
        this.j = exVar2;
        this.k = aw0Var;
        this.l = hu0Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ja1) h((hl) obj2, (e91) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        ja1 ja1Var = new ja1(this.h, this.i, this.j, this.k, this.l, hlVar);
        ja1Var.g = obj;
        return ja1Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.f;
        if (i == 0) {
            k2.B(obj);
            e91 e91Var = (e91) this.g;
            this.f = 1;
            obj = na1.e(e91Var, PointerEventPass.e, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        ot0 ot0Var = (ot0) obj;
        ie1 ie1Var = ie1.a;
        hu0 hu0Var = this.l;
        wl wlVar = this.h;
        if (ot0Var != null) {
            ot0Var.a();
            yi0.y(wlVar, null, null, new ha1(hu0Var, null), 3);
            this.i.g(new io0(ot0Var.c));
            return ie1Var;
        }
        yi0.y(wlVar, null, null, new ia1(hu0Var, null), 3);
        ex exVar = this.j;
        if (exVar == null) {
            return null;
        }
        exVar.g(new io0(((ot0) this.k.d).c));
        return ie1Var;
    }
}

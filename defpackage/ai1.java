package defpackage;

import android.view.View;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ai1 extends z81 implements gx {
    public int h;
    public final /* synthetic */ ov0 i;
    public final /* synthetic */ View j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai1(ov0 ov0Var, View view, hl hlVar) {
        super(2, hlVar);
        this.i = ov0Var;
        this.j = view;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ai1) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new ai1(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        ov0 ov0Var = this.i;
        View view = this.j;
        try {
            if (i == 0) {
                k2.B(obj);
                this.h = 1;
                Object objH = g60.H(ov0Var.r, new jv0(2, null), this);
                if (objH != coroutineSingletons) {
                    objH = ie1Var;
                }
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(obj);
            }
            if (ji1.b(view) == ov0Var) {
                view.setTag(2131034150, null);
            }
            return ie1Var;
        } catch (Throwable th) {
            if (ji1.b(view) == ov0Var) {
                view.setTag(2131034150, null);
            }
            throw th;
        }
    }
}

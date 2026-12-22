package defpackage;

import android.view.Surface;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class a9 extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ q4 j;
    public final /* synthetic */ Surface k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(q4 q4Var, Surface surface, int i, int i2, hl hlVar) {
        super(2, hlVar);
        this.j = q4Var;
        this.k = surface;
        this.l = i;
        this.m = i2;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((a9) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        a9 a9Var = new a9(this.j, this.k, this.l, this.m, hlVar);
        a9Var.i = obj;
        return a9Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        wl wlVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        q4 q4Var = this.j;
        if (i != 0) {
            if (i == 1) {
                wlVar = (wl) this.i;
                k2.B(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(obj);
            }
            return ie1Var;
        }
        k2.B(obj);
        wlVar = (wl) this.i;
        g71 g71Var = q4Var.d;
        if (g71Var != null) {
            this.i = wlVar;
            this.h = 1;
            g71Var.a(null);
            Object objV = g71Var.v(this);
            if (objV != coroutineSingletons) {
                objV = ie1Var;
            }
            if (objV == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        z8 z8Var = new z8(q4Var, wlVar);
        hd hdVar = q4Var.b;
        if (hdVar != null) {
            Integer num = new Integer(this.l);
            Integer num2 = new Integer(this.m);
            this.i = null;
            this.h = 2;
            Surface surface = this.k;
            hdVar.getClass();
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            hd hdVar2 = new hd(hdVar.l, hdVar.m, this);
            hdVar2.h = z8Var;
            hdVar2.i = surface;
            hdVar2.j = iIntValue;
            hdVar2.k = iIntValue2;
            hdVar2.k(ie1.a);
            if (ie1Var == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return ie1Var;
    }
}

package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class qp extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ zp j;
    public final /* synthetic */ g91 k;
    public final /* synthetic */ v6 l;
    public final /* synthetic */ f4 m;
    public final /* synthetic */ sp n;
    public final /* synthetic */ sp o;
    public final /* synthetic */ rp p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp(zp zpVar, g91 g91Var, v6 v6Var, f4 f4Var, sp spVar, sp spVar2, rp rpVar, hl hlVar) {
        super(2, hlVar);
        this.j = zpVar;
        this.k = g91Var;
        this.l = v6Var;
        this.m = f4Var;
        this.n = spVar;
        this.o = spVar2;
        this.p = rpVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((qp) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        sp spVar = this.o;
        rp rpVar = this.p;
        qp qpVar = new qp(this.j, this.k, this.l, this.m, this.n, spVar, rpVar, hlVar);
        qpVar.i = obj;
        return qpVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [wl] */
    /* JADX WARN: Type inference failed for: r2v11, types: [wl] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        ?? r2 = this.h;
        ie1 ie1Var = ie1.a;
        zp zpVar = this.j;
        try {
            if (r2 == 0) {
                k2.B(obj);
                wl wlVar = (wl) this.i;
                Orientation orientation = zpVar.s;
                g91 g91Var = this.k;
                v6 v6Var = this.l;
                f4 f4Var = this.m;
                sp spVar = this.n;
                sp spVar2 = this.o;
                rp rpVar = this.p;
                this.i = wlVar;
                this.h = 1;
                float f = pp.a;
                Object objK = vi1.k(g91Var, new op(spVar2, new zv0(), orientation, v6Var, rpVar, spVar, f4Var, null), this);
                r2 = objK;
                if (objK != coroutineSingletons) {
                    r2 = ie1Var;
                }
                if (r2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (r2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r2 = (wl) this.i;
                k2.B(obj);
            }
        } catch (CancellationException e) {
            ab abVar = zpVar.w;
            if (abVar != null) {
                abVar.n(ip.a);
            }
            if (!wi0.K(r2)) {
                throw e;
            }
        }
        return ie1Var;
    }
}

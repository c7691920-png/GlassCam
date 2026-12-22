package defpackage;

import androidx.compose.foundation.MutatePriority;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class cl extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ dl j;
    public final /* synthetic */ se1 k;
    public final /* synthetic */ oa l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl(dl dlVar, se1 se1Var, oa oaVar, hl hlVar) {
        super(2, hlVar);
        this.j = dlVar;
        this.k = se1Var;
        this.l = oaVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((cl) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        cl clVar = new cl(this.j, this.k, this.l, hlVar);
        clVar.i = obj;
        return clVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        dl dlVar = this.j;
        try {
            try {
                if (i == 0) {
                    k2.B(obj);
                    r60 r60VarT = yi0.t(((wl) this.i).getCoroutineContext());
                    dlVar.z = true;
                    p11 p11Var = dlVar.r;
                    MutatePriority mutatePriority = MutatePriority.d;
                    bl blVar = new bl(this.k, dlVar, this.l, r60VarT, null);
                    this.h = 1;
                    if (p11Var.e(mutatePriority, blVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    k2.B(obj);
                }
                dlVar.u.e();
                dlVar.z = false;
                dlVar.u.b(null);
                dlVar.x = false;
                return ie1.a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            dlVar.z = false;
            dlVar.u.b(null);
            dlVar.x = false;
            throw th;
        }
    }
}

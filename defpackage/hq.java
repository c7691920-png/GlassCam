package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class hq extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ iq j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq(iq iqVar, long j, hl hlVar) {
        super(2, hlVar);
        this.j = iqVar;
        this.k = j;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((hq) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        hq hqVar = new hq(this.j, this.k, hlVar);
        hqVar.i = obj;
        return hqVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            wl wlVar = (wl) this.i;
            iq iqVar = this.j;
            hx hxVar = iqVar.E;
            boolean z = iqVar.F;
            long jF = cf1.f(z ? -1.0f : 1.0f, this.k);
            Orientation orientation = iqVar.B;
            dq dqVar = eq.a;
            Float f = new Float(orientation == Orientation.d ? cf1.c(jF) : cf1.b(jF));
            this.h = 1;
            if (hxVar.e(wlVar, f, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1.a;
    }
}

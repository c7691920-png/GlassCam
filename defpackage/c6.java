package defpackage;

import androidx.compose.ui.viewinterop.AndroidViewHolder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class c6 extends z81 implements gx {
    public int h;
    public final /* synthetic */ AndroidViewHolder i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(AndroidViewHolder androidViewHolder, long j, hl hlVar) {
        super(2, hlVar);
        this.i = androidViewHolder;
        this.j = j;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((c6) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new c6(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            dn0 dn0Var = this.i.d;
            this.h = 1;
            if (dn0Var.b(this.j, this) == coroutineSingletons) {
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

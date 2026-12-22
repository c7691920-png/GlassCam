package defpackage;

import androidx.compose.ui.viewinterop.AndroidViewHolder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class b6 extends z81 implements gx {
    public int h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ AndroidViewHolder j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(boolean z, AndroidViewHolder androidViewHolder, long j, hl hlVar) {
        super(2, hlVar);
        this.i = z;
        this.j = androidViewHolder;
        this.k = j;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((b6) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new b6(this.i, this.j, this.k, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            boolean z = this.i;
            AndroidViewHolder androidViewHolder = this.j;
            if (z) {
                dn0 dn0Var = androidViewHolder.d;
                this.h = 2;
                if (dn0Var.a(this.k, 0L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                dn0 dn0Var2 = androidViewHolder.d;
                this.h = 1;
                if (dn0Var2.a(0L, this.k, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1.a;
    }
}

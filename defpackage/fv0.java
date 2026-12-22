package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class fv0 implements n71, su, nx {
    public final /* synthetic */ hm0 d;

    public fv0(hm0 hm0Var) {
        this.d = hm0Var;
    }

    @Override // defpackage.su
    public final Object c(tu tuVar, hl hlVar) {
        ((p71) this.d).c(tuVar, hlVar);
        return CoroutineSingletons.d;
    }

    @Override // defpackage.nx
    public final su e(pl plVar, int i, BufferOverflow bufferOverflow) {
        return ((((i < 0 || i >= 2) && i != -2) || bufferOverflow != BufferOverflow.e) && !((i == 0 || i == -3) && bufferOverflow == BufferOverflow.d)) ? new qe(this, plVar, i, bufferOverflow) : this;
    }

    @Override // defpackage.n71
    public final Object getValue() {
        return ((p71) this.d).getValue();
    }
}

package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class qe extends pe {
    @Override // defpackage.pe
    public final pe a(pl plVar, int i, BufferOverflow bufferOverflow) {
        return new qe(this.g, plVar, i, bufferOverflow);
    }

    @Override // defpackage.pe
    public final su b() {
        return this.g;
    }

    @Override // defpackage.pe
    public final Object d(tu tuVar, hl hlVar) {
        Object objC = this.g.c(tuVar, hlVar);
        return objC == CoroutineSingletons.d ? objC : ie1.a;
    }
}

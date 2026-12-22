package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class ve extends pe {
    public final z81 h;

    /* JADX WARN: Multi-variable type inference failed */
    public ve(hx hxVar, su suVar, pl plVar, int i, BufferOverflow bufferOverflow) {
        super(suVar, plVar, i, bufferOverflow);
        this.h = (z81) hxVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [hx, z81] */
    @Override // defpackage.pe
    public final pe a(pl plVar, int i, BufferOverflow bufferOverflow) {
        return new ve(this.h, this.g, plVar, i, bufferOverflow);
    }

    @Override // defpackage.pe
    public final Object d(tu tuVar, hl hlVar) {
        Object objX = wi0.x(new ue(this, tuVar, null), hlVar);
        return objX == CoroutineSingletons.d ? objX : ie1.a;
    }
}

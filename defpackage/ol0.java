package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class ol0 {
    public final a41 a = new a41(0, 16, BufferOverflow.e);

    public final Object a(b60 b60Var, il ilVar) {
        Object objB = this.a.b(b60Var, ilVar);
        return objB == CoroutineSingletons.d ? objB : ie1.a;
    }

    public final void b(b60 b60Var) {
        this.a.q(b60Var);
    }
}

package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h60 extends cx0 {
    public int e;
    public final /* synthetic */ gx f;
    public final /* synthetic */ hl g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h60(hl hlVar, hl hlVar2, gx gxVar) {
        super(hlVar);
        this.f = gxVar;
        this.g = hlVar2;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.e = 2;
            k2.B(obj);
            return obj;
        }
        this.e = 1;
        k2.B(obj);
        gx gxVar = this.f;
        g60.t(gxVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        od1.u(2, gxVar);
        return gxVar.f(this.g, this);
    }
}

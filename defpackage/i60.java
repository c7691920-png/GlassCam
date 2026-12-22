package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i60 extends il {
    public int g;
    public final /* synthetic */ gx h;
    public final /* synthetic */ hl i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i60(hl hlVar, pl plVar, gx gxVar, hl hlVar2) {
        super(hlVar, plVar);
        this.h = gxVar;
        this.i = hlVar2;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        int i = this.g;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.g = 2;
            k2.B(obj);
            return obj;
        }
        this.g = 1;
        k2.B(obj);
        gx gxVar = this.h;
        g60.t(gxVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        od1.u(2, gxVar);
        return gxVar.f(this.i, this);
    }
}

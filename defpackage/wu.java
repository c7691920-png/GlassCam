package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class wu extends z81 implements hx {
    public int h;
    public /* synthetic */ tu i;
    public /* synthetic */ Object j;
    public final /* synthetic */ cv k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu(cv cvVar, hl hlVar) {
        super(3, hlVar);
        this.k = cvVar;
    }

    @Override // defpackage.hx
    public final Object e(Object obj, Object obj2, Object obj3) {
        wu wuVar = new wu(this.k, (hl) obj3);
        wuVar.i = (tu) obj;
        wuVar.j = obj2;
        return wuVar.k(ie1.a);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        tu tuVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i != 0) {
            if (i == 1) {
                tuVar = this.i;
                k2.B(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(obj);
            }
            return ie1.a;
        }
        k2.B(obj);
        tuVar = this.i;
        Object obj2 = this.j;
        this.i = tuVar;
        this.h = 1;
        obj = this.k.f(obj2, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        this.i = null;
        this.h = 2;
        if (tuVar.b(obj, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return ie1.a;
    }
}

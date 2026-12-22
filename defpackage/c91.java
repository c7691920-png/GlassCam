package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class c91 extends z81 implements gx {
    public int h;
    public final /* synthetic */ long i;
    public final /* synthetic */ e91 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c91(long j, e91 e91Var, hl hlVar) {
        super(2, hlVar);
        this.i = j;
        this.j = e91Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((c91) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new c91(this.i, this.j, hlVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        pd pdVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        long j = this.i;
        if (i != 0) {
            if (i == 1) {
                k2.B(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(obj);
            }
            pdVar = this.j.f;
            if (pdVar != null) {
                pdVar.o(k2.m(new kt0(j)));
            }
            return ie1.a;
        }
        k2.B(obj);
        this.h = 1;
        if (f60.p(j - 1, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        this.h = 2;
        if (f60.p(1L, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        pdVar = this.j.f;
        if (pdVar != null) {
            pdVar.o(k2.m(new kt0(j)));
        }
        return ie1.a;
    }
}

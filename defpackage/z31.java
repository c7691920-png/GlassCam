package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class z31 extends il {
    public a41 g;
    public tu h;
    public b41 i;
    public r60 j;
    public /* synthetic */ Object k;
    public final /* synthetic */ a41 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z31(a41 a41Var, hl hlVar) {
        super(hlVar);
        this.l = a41Var;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) throws Throwable {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        a41.k(this.l, null, this);
        return CoroutineSingletons.d;
    }
}

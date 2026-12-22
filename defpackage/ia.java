package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class ia extends z81 implements gx {
    public int h;
    public final /* synthetic */ ka i;
    public final /* synthetic */ u8 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(ka kaVar, u8 u8Var, hl hlVar) {
        super(2, hlVar);
        this.i = kaVar;
        this.j = u8Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((ia) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new ia(this.i, this.j, hlVar);
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        ea laVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            ka kaVar = this.i;
            if (kaVar.p) {
                if (kaVar.d.p) {
                    laVar = (ea) go0.c(kaVar, ka.s);
                    if (laVar == null) {
                        laVar = new la(kaVar);
                    }
                } else {
                    laVar = null;
                }
                if (laVar != null) {
                    un0 un0VarT = g60.T(kaVar);
                    this.h = 1;
                    if (laVar.k0(un0VarT, this.j, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k2.B(obj);
        }
        return ie1.a;
    }
}

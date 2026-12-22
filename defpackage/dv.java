package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class dv extends z81 implements gx {
    public int h;
    public final /* synthetic */ l71 i;
    public final /* synthetic */ su j;
    public final /* synthetic */ p71 k;
    public final /* synthetic */ Float l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv(l71 l71Var, su suVar, p71 p71Var, Float f, hl hlVar) {
        super(2, hlVar);
        this.i = l71Var;
        this.j = suVar;
        this.k = p71Var;
        this.l = f;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((dv) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        return new dv(this.i, this.j, this.k, this.l, hlVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d A[RETURN] */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        ie1 ie1Var = ie1.a;
        su suVar = this.j;
        p71 p71Var = this.k;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    k2.B(obj);
                    this.h = 3;
                    if (suVar.c(p71Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            k2.B(obj);
        } else {
            k2.B(obj);
            it0 it0Var = c41.a;
            l71 l71Var = this.i;
            if (l71Var == it0Var) {
                this.h = 1;
                if (suVar.c(p71Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (l71Var == c41.b) {
                t81 t81VarH = p71Var.h();
                bv bvVar = new bv(2, null);
                this.h = 2;
                if (g60.H(t81VarH, bvVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                this.h = 3;
                if (suVar.c(p71Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                t81 t81VarH2 = p71Var.h();
                j71 j71Var = new j71(l71Var, null);
                int i2 = xu.a;
                or orVar = or.d;
                BufferOverflow bufferOverflow = BufferOverflow.d;
                su suVarC = g60.C(g60.C(new q7(6, new ve(j71Var, t81VarH2, orVar, -2, bufferOverflow), new k71(2, null))));
                cv cvVar = new cv(suVar, p71Var, this.l, null);
                this.h = 4;
                Object objC = new ve(new wu(cvVar, null), suVarC, orVar, -2, bufferOverflow).e(orVar, 0, bufferOverflow).c(ao0.d, this);
                if (objC != coroutineSingletons) {
                    objC = ie1Var;
                }
                if (objC != coroutineSingletons) {
                    objC = ie1Var;
                }
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return ie1Var;
    }
}

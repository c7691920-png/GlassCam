package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.SharingCommand;

/* JADX INFO: loaded from: classes.dex */
public final class cv extends z81 implements gx {
    public int h;
    public /* synthetic */ Object i;
    public final /* synthetic */ su j;
    public final /* synthetic */ p71 k;
    public final /* synthetic */ Float l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv(su suVar, p71 p71Var, Float f, hl hlVar) {
        super(2, hlVar);
        this.j = suVar;
        this.k = p71Var;
        this.l = f;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((cv) h((hl) obj2, (SharingCommand) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        cv cvVar = new cv(this.j, this.k, this.l, hlVar);
        cvVar.i = obj;
        return cvVar;
    }

    @Override // defpackage.b9
    public final Object k(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.h;
        if (i == 0) {
            k2.B(obj);
            int iOrdinal = ((SharingCommand) this.i).ordinal();
            p71 p71Var = this.k;
            if (iOrdinal == 0) {
                this.h = 1;
                if (this.j.c(p71Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new ei();
                }
                jr jrVar = f60.s;
                Float f = this.l;
                if (f == jrVar) {
                    throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                }
                p71Var.j(null, f);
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

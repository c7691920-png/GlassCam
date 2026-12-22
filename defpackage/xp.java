package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class xp extends z81 implements gx {
    public aw0 h;
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ aw0 k;
    public final /* synthetic */ zp l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp(aw0 aw0Var, zp zpVar, hl hlVar) {
        super(2, hlVar);
        this.k = aw0Var;
        this.l = zpVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((xp) h((hl) obj2, (ex) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        xp xpVar = new xp(this.k, this.l, hlVar);
        xpVar.j = obj;
        return xpVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0041 -> B:25:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:24:0x0050). Please report as a decompilation issue!!! */
    @Override // defpackage.b9
    public final Object k(Object obj) throws Throwable {
        ex exVar;
        aw0 aw0Var;
        Object obj2;
        mp mpVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.i;
        if (i == 0) {
            k2.B(obj);
            exVar = (ex) this.j;
            aw0Var = this.k;
            obj2 = aw0Var.d;
            if (!(obj2 instanceof lp) || (obj2 instanceof ip)) {
                return ie1.a;
            }
            mpVar = null;
            jp jpVar = obj2 instanceof jp ? (jp) obj2 : null;
            if (jpVar != null) {
                exVar.g(jpVar);
            }
            ab abVar = this.l.w;
            if (abVar != null) {
                this.j = exVar;
                this.h = aw0Var;
                this.i = 1;
                obj = abVar.d(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            aw0Var.d = mpVar;
            aw0Var = this.k;
            obj2 = aw0Var.d;
            if (obj2 instanceof lp) {
            }
            return ie1.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        aw0Var = this.h;
        exVar = (ex) this.j;
        k2.B(obj);
        mpVar = (mp) obj;
        aw0Var.d = mpVar;
        aw0Var = this.k;
        obj2 = aw0Var.d;
        if (obj2 instanceof lp) {
        }
        return ie1.a;
    }
}

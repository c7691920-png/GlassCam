package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class f extends z81 implements gx {
    public boolean h;
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ hu0 k;
    public final /* synthetic */ long l;
    public final /* synthetic */ ol0 m;
    public final /* synthetic */ dg n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(hu0 hu0Var, long j, ol0 ol0Var, dg dgVar, hl hlVar) {
        super(2, hlVar);
        this.k = hu0Var;
        this.l = j;
        this.m = ol0Var;
        this.n = dgVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((f) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        f fVar = new f(this.k, this.l, this.m, this.n, hlVar);
        fVar.j = obj;
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6 A[RETURN] */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        r60 r60VarY;
        Object objB;
        boolean z;
        ju0 ju0Var;
        ku0 ku0Var;
        ku0 ku0Var2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.i;
        ie1 ie1Var = ie1.a;
        dg dgVar = this.n;
        ol0 ol0Var = this.m;
        if (i != 0) {
            if (i == 1) {
                r60VarY = (r60) this.j;
                k2.B(obj);
                objB = obj;
            } else if (i == 2) {
                z = this.h;
                k2.B(obj);
                if (z) {
                    ju0Var = new ju0(this.l);
                    ku0Var = new ku0(ju0Var);
                    this.j = ku0Var;
                    this.i = 3;
                    if (ol0Var.a(ju0Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ku0Var2 = ku0Var;
                    this.j = null;
                    this.i = 4;
                    if (ol0Var.a(ku0Var2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else if (i == 3) {
                ku0Var2 = (ku0) this.j;
                k2.B(obj);
                this.j = null;
                this.i = 4;
                if (ol0Var.a(ku0Var2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 4 && i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k2.B(obj);
            }
            dgVar.C = null;
            return ie1Var;
        }
        k2.B(obj);
        r60VarY = yi0.y((wl) this.j, null, null, new e(this.n, this.l, this.m, null), 3);
        this.j = r60VarY;
        this.i = 1;
        objB = this.k.b(this);
        if (objB == coroutineSingletons) {
            return coroutineSingletons;
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        if (r60VarY.b()) {
            this.j = null;
            this.h = zBooleanValue;
            this.i = 2;
            r60VarY.a(null);
            Object objV = r60VarY.v(this);
            if (objV != coroutineSingletons) {
                objV = ie1Var;
            }
            if (objV == coroutineSingletons) {
                return coroutineSingletons;
            }
            z = zBooleanValue;
            if (z) {
                ju0Var = new ju0(this.l);
                ku0Var = new ku0(ju0Var);
                this.j = ku0Var;
                this.i = 3;
                if (ol0Var.a(ju0Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                ku0Var2 = ku0Var;
                this.j = null;
                this.i = 4;
                if (ol0Var.a(ku0Var2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            ju0 ju0Var2 = dgVar.C;
            if (ju0Var2 != null) {
                b60 ku0Var3 = zBooleanValue ? new ku0(ju0Var2) : new iu0(ju0Var2);
                this.j = null;
                this.i = 5;
                if (ol0Var.a(ku0Var3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        dgVar.C = null;
        return ie1Var;
    }
}

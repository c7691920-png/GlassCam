package defpackage;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class n11 extends z81 implements gx {
    public long h;
    public int i;
    public /* synthetic */ long j;
    public final /* synthetic */ p11 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n11(p11 p11Var, hl hlVar) {
        super(2, hlVar);
        this.k = p11Var;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        long j = ((cf1) obj).a;
        n11 n11Var = new n11(this.k, (hl) obj2);
        n11Var.j = j;
        return n11Var.k(ie1.a);
    }

    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        n11 n11Var = new n11(this.k, hlVar);
        n11Var.j = ((cf1) obj).a;
        return n11Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        long j;
        Object objB;
        Object objB2;
        long j2;
        long j3;
        Object objA;
        long j4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i = this.i;
        p11 p11Var = this.k;
        if (i != 0) {
            if (i == 1) {
                j = this.j;
                k2.B(obj);
                objB = obj;
            } else if (i == 2) {
                j2 = this.h;
                j = this.j;
                k2.B(obj);
                objB2 = obj;
                j3 = ((cf1) objB2).a;
                dn0 dn0Var = p11Var.f;
                long jD = cf1.d(j2, j3);
                this.j = j;
                this.h = j3;
                this.i = 3;
                objA = dn0Var.a(jD, j3, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                j4 = j;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j5 = this.h;
                j4 = this.j;
                k2.B(obj);
                j3 = j5;
                objA = obj;
            }
            return new cf1(cf1.d(j4, cf1.d(j3, ((cf1) objA).a)));
        }
        k2.B(obj);
        j = this.j;
        dn0 dn0Var2 = p11Var.f;
        this.j = j;
        this.i = 1;
        objB = dn0Var2.b(j, this);
        if (objB == coroutineSingletons) {
            return coroutineSingletons;
        }
        long jD2 = cf1.d(j, ((cf1) objB).a);
        this.j = j;
        this.h = jD2;
        this.i = 2;
        objB2 = p11Var.b(jD2, this);
        if (objB2 == coroutineSingletons) {
            return coroutineSingletons;
        }
        j2 = jD2;
        j3 = ((cf1) objB2).a;
        dn0 dn0Var3 = p11Var.f;
        long jD3 = cf1.d(j2, j3);
        this.j = j;
        this.h = j3;
        this.i = 3;
        objA = dn0Var3.a(jD3, j3, this);
        if (objA == coroutineSingletons) {
            return coroutineSingletons;
        }
        j4 = j;
        return new cf1(cf1.d(j4, cf1.d(j3, ((cf1) objA).a)));
    }
}

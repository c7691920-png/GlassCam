package defpackage;

import androidx.compose.foundation.MutatePriority;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class pm0 extends z81 implements gx {
    public sm0 h;
    public Object i;
    public Object j;
    public qm0 k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ MutatePriority n;
    public final /* synthetic */ qm0 o;
    public final /* synthetic */ z81 p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public pm0(MutatePriority mutatePriority, qm0 qm0Var, gx gxVar, Object obj, hl hlVar) {
        super(2, hlVar);
        this.n = mutatePriority;
        this.o = qm0Var;
        this.p = (z81) gxVar;
        this.q = obj;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((pm0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [gx, z81] */
    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        pm0 pm0Var = new pm0(this.n, this.o, this.p, this.q, hlVar);
        pm0Var.m = obj;
        return pm0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [gx] */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        qm0 qm0Var;
        Object obj2;
        mm0 mm0Var;
        sm0 sm0Var;
        ?? r5;
        mm0 mm0Var2;
        qm0 qm0Var2;
        Throwable th;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        ?? r1 = this.l;
        try {
            try {
                if (r1 == 0) {
                    k2.B(obj);
                    nl nlVarC = ((wl) this.m).getCoroutineContext().c(d2.B);
                    g60.s(nlVarC);
                    mm0 mm0Var3 = new mm0(this.n, (r60) nlVarC);
                    loop2: while (true) {
                        qm0Var = this.o;
                        AtomicReference atomicReference3 = qm0Var.a;
                        mm0 mm0Var4 = (mm0) atomicReference3.get();
                        if (mm0Var4 != null && mm0Var3.a.compareTo(mm0Var4.a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(mm0Var4, mm0Var3)) {
                                if (mm0Var4 != null) {
                                    mm0Var4.b.a(new af("Mutation interrupted", 3));
                                }
                                this.m = mm0Var3;
                                um0 um0Var = qm0Var.b;
                                this.h = um0Var;
                                z81 z81Var = this.p;
                                this.i = z81Var;
                                Object obj3 = this.q;
                                this.j = obj3;
                                this.k = qm0Var;
                                this.l = 1;
                                if (um0Var.c(null, this) != coroutineSingletons) {
                                    obj2 = obj3;
                                    mm0Var = mm0Var3;
                                    sm0Var = um0Var;
                                    r5 = z81Var;
                                    break loop2;
                                }
                                return coroutineSingletons;
                            }
                        } while (atomicReference3.get() == mm0Var4);
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        qm0Var2 = (qm0) this.i;
                        sm0Var = this.h;
                        mm0Var2 = (mm0) this.m;
                        try {
                            k2.B(obj);
                            atomicReference2 = qm0Var2.a;
                            while (!atomicReference2.compareAndSet(mm0Var2, null) && atomicReference2.get() == mm0Var2) {
                            }
                            ((um0) sm0Var).d(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = qm0Var2.a;
                            while (!atomicReference.compareAndSet(mm0Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    qm0 qm0Var3 = this.k;
                    obj2 = this.j;
                    gx gxVar = (gx) this.i;
                    sm0 sm0Var2 = this.h;
                    mm0Var = (mm0) this.m;
                    k2.B(obj);
                    qm0Var = qm0Var3;
                    sm0Var = sm0Var2;
                    r5 = gxVar;
                }
                this.m = mm0Var;
                this.h = sm0Var;
                this.i = qm0Var;
                this.j = null;
                this.k = null;
                this.l = 2;
                Object objF = r5.f(obj2, this);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
                qm0Var2 = qm0Var;
                obj = objF;
                mm0Var2 = mm0Var;
                atomicReference2 = qm0Var2.a;
                while (!atomicReference2.compareAndSet(mm0Var2, null)) {
                }
                ((um0) sm0Var).d(null);
                return obj;
            } catch (Throwable th3) {
                mm0Var2 = mm0Var;
                qm0Var2 = qm0Var;
                th = th3;
                atomicReference = qm0Var2.a;
                while (!atomicReference.compareAndSet(mm0Var2, null) && atomicReference.get() == mm0Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((um0) r1).d(null);
            throw th4;
        }
    }
}

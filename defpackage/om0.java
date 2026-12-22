package defpackage;

import androidx.compose.animation.core.MutatePriority;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class om0 extends z81 implements gx {
    public sm0 h;
    public Object i;
    public rm0 j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ MutatePriority m;
    public final /* synthetic */ rm0 n;
    public final /* synthetic */ z81 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public om0(MutatePriority mutatePriority, rm0 rm0Var, ex exVar, hl hlVar) {
        super(2, hlVar);
        this.m = mutatePriority;
        this.n = rm0Var;
        this.o = (z81) exVar;
    }

    @Override // defpackage.gx
    public final Object f(Object obj, Object obj2) {
        return ((om0) h((hl) obj2, (wl) obj)).k(ie1.a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ex, z81] */
    @Override // defpackage.b9
    public final hl h(hl hlVar, Object obj) {
        om0 om0Var = new om0(this.m, this.n, this.o, hlVar);
        om0Var.l = obj;
        return om0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [ex] */
    @Override // defpackage.b9
    public final Object k(Object obj) {
        rm0 rm0Var;
        ?? r3;
        nm0 nm0Var;
        sm0 sm0Var;
        sm0 sm0Var2;
        nm0 nm0Var2;
        rm0 rm0Var2;
        Throwable th;
        AtomicReference atomicReference;
        sm0 sm0Var3;
        AtomicReference atomicReference2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        ?? r1 = this.k;
        try {
            try {
                if (r1 == 0) {
                    k2.B(obj);
                    nl nlVarC = ((wl) this.l).getCoroutineContext().c(d2.B);
                    g60.s(nlVarC);
                    nm0 nm0Var3 = new nm0(this.m, (r60) nlVarC);
                    loop2: while (true) {
                        rm0Var = this.n;
                        AtomicReference atomicReference3 = rm0Var.a;
                        nm0 nm0Var4 = (nm0) atomicReference3.get();
                        if (nm0Var4 != null && nm0Var3.a.compareTo(nm0Var4.a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(nm0Var4, nm0Var3)) {
                                if (nm0Var4 != null) {
                                    nm0Var4.b.a(new af("Mutation interrupted", 4));
                                }
                                this.l = nm0Var3;
                                um0 um0Var = rm0Var.b;
                                this.h = um0Var;
                                z81 z81Var = this.o;
                                this.i = z81Var;
                                this.j = rm0Var;
                                this.k = 1;
                                if (um0Var.c(null, this) != coroutineSingletons) {
                                    r3 = z81Var;
                                    nm0Var = nm0Var3;
                                    sm0Var = um0Var;
                                    break loop2;
                                }
                                return coroutineSingletons;
                            }
                        } while (atomicReference3.get() == nm0Var4);
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        rm0Var2 = (rm0) this.i;
                        sm0 sm0Var4 = this.h;
                        nm0Var2 = (nm0) this.l;
                        try {
                            k2.B(obj);
                            sm0Var3 = sm0Var4;
                            atomicReference2 = rm0Var2.a;
                            while (!atomicReference2.compareAndSet(nm0Var2, null) && atomicReference2.get() == nm0Var2) {
                            }
                            ((um0) sm0Var3).d(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = rm0Var2.a;
                            while (!atomicReference.compareAndSet(nm0Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    rm0 rm0Var3 = this.j;
                    ex exVar = (ex) this.i;
                    sm0 sm0Var5 = this.h;
                    nm0Var = (nm0) this.l;
                    k2.B(obj);
                    rm0Var = rm0Var3;
                    r3 = exVar;
                    sm0Var = sm0Var5;
                }
                this.l = nm0Var;
                this.h = sm0Var2;
                this.i = rm0Var;
                this.j = null;
                this.k = 2;
                Object objG = r3.g(this);
                if (objG == coroutineSingletons) {
                    return coroutineSingletons;
                }
                rm0Var2 = rm0Var;
                obj = objG;
                nm0Var2 = nm0Var;
                sm0Var3 = sm0Var2;
                atomicReference2 = rm0Var2.a;
                while (!atomicReference2.compareAndSet(nm0Var2, null)) {
                }
                ((um0) sm0Var3).d(null);
                return obj;
            } catch (Throwable th3) {
                nm0Var2 = nm0Var;
                rm0Var2 = rm0Var;
                th = th3;
                atomicReference = rm0Var2.a;
                while (!atomicReference.compareAndSet(nm0Var2, null) && atomicReference.get() == nm0Var2) {
                }
                throw th;
            }
            sm0Var2 = sm0Var;
        } catch (Throwable th4) {
            ((um0) r1).d(null);
            throw th4;
        }
    }
}

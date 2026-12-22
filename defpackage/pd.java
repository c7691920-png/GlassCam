package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public class pd extends ko implements nd, xl, tg1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(pd.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(pd.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(pd.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final hl g;
    public final pl h;

    public pd(int i2, hl hlVar) {
        super(i2);
        this.g = hlVar;
        this.h = hlVar.m();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = r1.a;
    }

    public static Object E(bo0 bo0Var, Object obj, int i2, hx hxVar) {
        if ((obj instanceof di) || !od1.J(i2)) {
            return obj;
        }
        if (hxVar != null || (bo0Var instanceof ld)) {
            return new bi(obj, bo0Var instanceof ld ? (ld) bo0Var : null, hxVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(bo0 bo0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + bo0Var + ", already has " + obj).toString());
    }

    public final void A() {
        hl hlVar = this.g;
        Throwable th = null;
        io ioVar = hlVar instanceof io ? (io) hlVar : null;
        if (ioVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = io.k;
                Object obj = atomicReferenceFieldUpdater.get(ioVar);
                jr jrVar = wi0.d;
                if (obj != jrVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(ioVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(ioVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(ioVar, jrVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(ioVar) == jrVar);
            }
            if (th == null) {
                return;
            }
            l();
            G(th);
        }
    }

    @Override // defpackage.nd
    public final void B(Object obj) {
        n(this.f);
    }

    public final void C(Object obj, int i2, hx hxVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof bo0)) {
                if (obj2 instanceof qd) {
                    qd qdVar = (qd) obj2;
                    qdVar.getClass();
                    if (qd.c.compareAndSet(qdVar, 0, 1)) {
                        if (hxVar != null) {
                            j(hxVar, qdVar.a, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objE = E((bo0) obj2, obj, i2, hxVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objE)) {
                    if (!v()) {
                        l();
                    }
                    n(i2);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void D(rl rlVar) {
        ie1 ie1Var = ie1.a;
        hl hlVar = this.g;
        io ioVar = hlVar instanceof io ? (io) hlVar : null;
        C(ie1Var, (ioVar != null ? ioVar.g : null) == rlVar ? 4 : this.f, null);
    }

    @Override // defpackage.nd
    public final boolean G(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof bo0)) {
                return false;
            }
            qd qdVar = new qd(this, th, (obj instanceof ld) || (obj instanceof s11));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, qdVar)) {
                    bo0 bo0Var = (bo0) obj;
                    if (bo0Var instanceof ld) {
                        h((ld) obj, th);
                    } else if (bo0Var instanceof s11) {
                        k((s11) obj, th);
                    }
                    if (!v()) {
                        l();
                    }
                    n(this.f);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // defpackage.tg1
    public final void a(s11 s11Var, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = i;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        u(s11Var);
    }

    @Override // defpackage.ko
    public final void b(CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof bo0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof di) {
                return;
            }
            if (!(obj instanceof bi)) {
                bi biVar = new bi(obj, (ld) null, (hx) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, biVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            bi biVar2 = (bi) obj;
            if (biVar2.e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            bi biVarA = bi.a(biVar2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, biVarA)) {
                    ld ldVar = biVar2.b;
                    if (ldVar != null) {
                        h(ldVar, cancellationException);
                    }
                    hx hxVar = biVar2.c;
                    if (hxVar != null) {
                        j(hxVar, cancellationException, biVar2.a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // defpackage.ko
    public final hl c() {
        return this.g;
    }

    @Override // defpackage.ko
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // defpackage.ko
    public final Object e(Object obj) {
        return obj instanceof bi ? ((bi) obj).a : obj;
    }

    @Override // defpackage.ko
    public final Object g() {
        return j.get(this);
    }

    public final void h(ld ldVar, Throwable th) {
        try {
            switch (ldVar.a) {
                case 0:
                    ((ScheduledFuture) ldVar.b).cancel(false);
                    break;
                case 1:
                    ((ex) ldVar.b).g(th);
                    break;
                default:
                    ((to) ldVar.b).a();
                    break;
            }
        } catch (Throwable th2) {
            vi1.A(this.h, new ei("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.xl
    public final xl i() {
        hl hlVar = this.g;
        if (hlVar instanceof xl) {
            return (xl) hlVar;
        }
        return null;
    }

    public final void j(hx hxVar, Throwable th, Object obj) {
        pl plVar = this.h;
        try {
            hxVar.e(th, obj, plVar);
        } catch (Throwable th2) {
            vi1.A(plVar, new ei("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void k(s11 s11Var, Throwable th) {
        pl plVar = this.h;
        int i2 = i.get(this) & 536870911;
        if (i2 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            s11Var.g(i2, plVar);
        } catch (Throwable th2) {
            vi1.A(plVar, new ei("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
        to toVar = (to) atomicReferenceFieldUpdater.get(this);
        if (toVar == null) {
            return;
        }
        toVar.a();
        atomicReferenceFieldUpdater.set(this, zn0.d);
    }

    @Override // defpackage.hl
    public final pl m() {
        return this.h;
    }

    public final void n(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = i;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                hl hlVar = this.g;
                boolean z = i2 == 4;
                if (z || !(hlVar instanceof io) || od1.J(i2) != od1.J(this.f)) {
                    od1.S(this, hlVar, z);
                    return;
                }
                io ioVar = (io) hlVar;
                rl rlVar = ioVar.g;
                pl plVarM = ioVar.h.m();
                if (rlVar.i(plVarM)) {
                    rlVar.f(plVarM, this);
                    return;
                }
                js jsVarA = ac1.a();
                if (jsVarA.x()) {
                    jsVarA.n(this);
                    return;
                }
                jsVarA.w(true);
                try {
                    od1.S(this, hlVar, true);
                    do {
                    } while (jsVarA.z());
                } catch (Throwable th) {
                    try {
                        f(th);
                    } finally {
                        jsVarA.m(true);
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    @Override // defpackage.hl
    public final void o(Object obj) {
        Throwable thA = fx0.a(obj);
        if (thA != null) {
            obj = new di(thA, false);
        }
        C(obj, this.f, null);
    }

    public Throwable p(a70 a70Var) {
        return a70Var.g();
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        boolean zV = v();
        do {
            atomicIntegerFieldUpdater = i;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zV) {
                    A();
                }
                Object obj = j.get(this);
                if (obj instanceof di) {
                    throw ((di) obj).a;
                }
                if (od1.J(this.f)) {
                    r60 r60Var = (r60) this.h.c(d2.B);
                    if (r60Var != null && !r60Var.b()) {
                        CancellationException cancellationExceptionG = r60Var.g();
                        b(cancellationExceptionG);
                        throw cancellationExceptionG;
                    }
                }
                return e(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (((to) k.get(this)) == null) {
            s();
        }
        if (zV) {
            A();
        }
        return CoroutineSingletons.d;
    }

    public final void r() {
        to toVarS = s();
        if (toVarS == null || (j.get(this) instanceof bo0)) {
            return;
        }
        toVarS.a();
        k.set(this, zn0.d);
    }

    public final to s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        r60 r60Var = (r60) this.h.c(d2.B);
        if (r60Var == null) {
            return null;
        }
        to toVarV = yi0.v(r60Var, true, new bf(this, 0));
        do {
            atomicReferenceFieldUpdater = k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, toVarV)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return toVarV;
    }

    public final void t(ex exVar) {
        u(new ld(1, exVar));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(z());
        sb.append('(');
        sb.append(hm.g0(this.g));
        sb.append("){");
        Object obj = j.get(this);
        if (obj instanceof bo0) {
            str = "Active";
        } else {
            str = obj instanceof qd ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(hm.M(this));
        return sb.toString();
    }

    public final void u(bo0 bo0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof r1) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, bo0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof ld) || (obj instanceof s11)) {
                x(bo0Var, obj);
                throw null;
            }
            if (obj instanceof di) {
                di diVar = (di) obj;
                diVar.getClass();
                if (!di.b.compareAndSet(diVar, 0, 1)) {
                    x(bo0Var, obj);
                    throw null;
                }
                if (obj instanceof qd) {
                    if (!(obj instanceof di)) {
                        diVar = null;
                    }
                    Throwable th = diVar != null ? diVar.a : null;
                    if (bo0Var instanceof ld) {
                        h((ld) bo0Var, th);
                        return;
                    } else {
                        k((s11) bo0Var, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof bi)) {
                if (bo0Var instanceof s11) {
                    return;
                }
                bi biVar = new bi(obj, (ld) bo0Var, (hx) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, biVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            bi biVar2 = (bi) obj;
            if (biVar2.b != null) {
                x(bo0Var, obj);
                throw null;
            }
            if (bo0Var instanceof s11) {
                return;
            }
            ld ldVar = (ld) bo0Var;
            Throwable th2 = biVar2.e;
            if (th2 != null) {
                h(ldVar, th2);
                return;
            }
            bi biVarA = bi.a(biVar2, ldVar, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, biVarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    public final boolean v() {
        if (this.f == 2) {
            hl hlVar = this.g;
            g60.t(hlVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (io.k.get((io) hlVar) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.nd
    public final void w(Object obj, hx hxVar) {
        C(obj, this.f, hxVar);
    }

    @Override // defpackage.nd
    public final jr y(Object obj, hx hxVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z = obj2 instanceof bo0;
            jr jrVar = od1.a;
            if (!z) {
                boolean z2 = obj2 instanceof bi;
                return null;
            }
            Object objE = E((bo0) obj2, obj, this.f, hxVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objE)) {
                    if (v()) {
                        return jrVar;
                    }
                    l();
                    return jrVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public String z() {
        return "CancellableContinuation";
    }
}

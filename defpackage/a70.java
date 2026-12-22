package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public class a70 implements r60, sr0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(a70.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(a70.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public a70(boolean z) {
        this._state$volatile = z ? f60.q : f60.p;
    }

    public static df V(zd0 zd0Var) {
        while (zd0Var.i()) {
            zd0 zd0VarF = zd0Var.f();
            if (zd0VarF == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zd0.e;
                Object obj = atomicReferenceFieldUpdater.get(zd0Var);
                while (true) {
                    zd0Var = (zd0) obj;
                    if (!zd0Var.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(zd0Var);
                }
            } else {
                zd0Var = zd0VarF;
            }
        }
        while (true) {
            zd0Var = zd0Var.h();
            if (!zd0Var.i()) {
                if (zd0Var instanceof df) {
                    return (df) zd0Var;
                }
                if (zd0Var instanceof xn0) {
                    return null;
                }
            }
        }
    }

    public static String c0(Object obj) {
        if (!(obj instanceof z60)) {
            if (obj instanceof s40) {
                return ((s40) obj).b() ? "Active" : "New";
            }
            return obj instanceof di ? "Cancelled" : "Completed";
        }
        z60 z60Var = (z60) obj;
        if (z60Var.e()) {
            return "Cancelling";
        }
        return z60.e.get(z60Var) != 0 ? "Completing" : "Active";
    }

    public final boolean A(Object obj) {
        jr jrVar;
        Object objD0 = f60.k;
        if (M()) {
            do {
                Object obj2 = d.get(this);
                if (obj2 instanceof s40) {
                    if (obj2 instanceof z60) {
                        z60 z60Var = (z60) obj2;
                        z60Var.getClass();
                        if (z60.e.get(z60Var) != 0) {
                        }
                    }
                    objD0 = d0(obj2, new di(I(obj), false));
                }
                objD0 = f60.k;
                break;
            } while (objD0 == f60.m);
            if (objD0 == f60.l) {
                return true;
            }
        }
        if (objD0 == f60.k) {
            Throwable thI = null;
            loop1: while (true) {
                Object obj3 = d.get(this);
                if (obj3 instanceof z60) {
                    synchronized (obj3) {
                        try {
                            z60 z60Var2 = (z60) obj3;
                            z60Var2.getClass();
                            if (z60.g.get(z60Var2) == f60.o) {
                                jrVar = f60.n;
                            } else {
                                boolean zE = ((z60) obj3).e();
                                if (thI == null) {
                                    thI = I(obj);
                                }
                                ((z60) obj3).a(thI);
                                Throwable thC = zE ? null : ((z60) obj3).c();
                                if (thC != null) {
                                    W(((z60) obj3).d, thC);
                                }
                                jrVar = f60.k;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (obj3 instanceof s40) {
                    if (thI == null) {
                        thI = I(obj);
                    }
                    s40 s40Var = (s40) obj3;
                    if (s40Var.b()) {
                        xn0 xn0VarN = N(s40Var);
                        if (xn0VarN == null) {
                            continue;
                        } else {
                            z60 z60Var3 = new z60(xn0VarN, thI);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, s40Var, z60Var3)) {
                                    W(xn0VarN, thI);
                                    jrVar = f60.k;
                                } else if (atomicReferenceFieldUpdater.get(this) != s40Var) {
                                }
                            }
                        }
                    } else {
                        Object objD1 = d0(obj3, new di(thI, false));
                        if (objD1 == f60.k) {
                            throw new IllegalStateException(("Cannot happen in " + obj3).toString());
                        }
                        if (objD1 != f60.m) {
                            objD0 = objD1;
                            break;
                        }
                    }
                } else {
                    jrVar = f60.n;
                }
                objD0 = jrVar;
                break;
            }
        }
        if (objD0 != f60.k && objD0 != f60.l) {
            if (objD0 == f60.n) {
                return false;
            }
            x(objD0);
        }
        return true;
    }

    public void C(CancellationException cancellationException) {
        A(cancellationException);
    }

    public final boolean D(Throwable th) {
        if (S()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        cf cfVar = (cf) e.get(this);
        if (cfVar == null || cfVar == zn0.d) {
            return z;
        }
        return cfVar.c(th) || z;
    }

    public String E() {
        return "Job was cancelled";
    }

    public boolean F(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return A(th) && L();
    }

    public final void H(s40 s40Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        cf cfVar = (cf) atomicReferenceFieldUpdater.get(this);
        if (cfVar != null) {
            cfVar.a();
            atomicReferenceFieldUpdater.set(this, zn0.d);
        }
        ei eiVar = null;
        di diVar = obj instanceof di ? (di) obj : null;
        Throwable th = diVar != null ? diVar.a : null;
        if (s40Var instanceof w60) {
            try {
                ((w60) s40Var).l(th);
                return;
            } catch (Throwable th2) {
                P(new ei("Exception in completion handler " + s40Var + " for " + this, th2));
                return;
            }
        }
        xn0 xn0VarD = s40Var.d();
        if (xn0VarD != null) {
            xn0VarD.e(new qd0(1), 1);
            Object obj2 = zd0.d.get(xn0VarD);
            g60.t(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (zd0 zd0VarH = (zd0) obj2; !zd0VarH.equals(xn0VarD); zd0VarH = zd0VarH.h()) {
                if (zd0VarH instanceof w60) {
                    try {
                        ((w60) zd0VarH).l(th);
                    } catch (Throwable th3) {
                        if (eiVar != null) {
                            hm.m(eiVar, th3);
                        } else {
                            eiVar = new ei("Exception in completion handler " + zd0VarH + " for " + this, th3);
                        }
                    }
                }
            }
            if (eiVar != null) {
                P(eiVar);
            }
        }
    }

    public final Throwable I(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        a70 a70Var = (a70) ((sr0) obj);
        Object obj2 = d.get(a70Var);
        if (obj2 instanceof z60) {
            thC = ((z60) obj2).c();
        } else if (obj2 instanceof di) {
            thC = ((di) obj2).a;
        } else {
            if (obj2 instanceof s40) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            thC = null;
        }
        CancellationException s60Var = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (s60Var == null) {
            s60Var = new s60("Parent job is ".concat(c0(obj2)), thC, a70Var);
        }
        return s60Var;
    }

    public final Object J(z60 z60Var, Object obj) {
        Throwable thK;
        di diVar = obj instanceof di ? (di) obj : null;
        Throwable th = diVar != null ? diVar.a : null;
        synchronized (z60Var) {
            z60Var.e();
            ArrayList<Throwable> arrayListF = z60Var.f(th);
            thK = K(z60Var, arrayListF);
            if (thK != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                for (Throwable th2 : arrayListF) {
                    if (th2 != thK && th2 != thK && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        hm.m(thK, th2);
                    }
                }
            }
        }
        if (thK != null && thK != th) {
            obj = new di(thK, false);
        }
        if (thK != null && (D(thK) || O(thK))) {
            g60.t(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            di.b.compareAndSet((di) obj, 0, 1);
        }
        X(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        Object t40Var = obj instanceof s40 ? new t40((s40) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, z60Var, t40Var) && atomicReferenceFieldUpdater.get(this) == z60Var) {
        }
        H(z60Var, obj);
        return obj;
    }

    public final Throwable K(z60 z60Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (z60Var.e()) {
                return new s60(E(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof kc1) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof kc1)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean L() {
        return true;
    }

    public boolean M() {
        return this instanceof ai;
    }

    public final xn0 N(s40 s40Var) {
        xn0 xn0VarD = s40Var.d();
        if (xn0VarD != null) {
            return xn0VarD;
        }
        if (s40Var instanceof lr) {
            return new xn0();
        }
        if (s40Var instanceof w60) {
            a0((w60) s40Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + s40Var).toString());
    }

    public boolean O(Throwable th) {
        return false;
    }

    public void P(ei eiVar) {
        throw eiVar;
    }

    public final void Q(r60 r60Var) {
        zn0 zn0Var = zn0.d;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        if (r60Var == null) {
            atomicReferenceFieldUpdater.set(this, zn0Var);
            return;
        }
        r60Var.h();
        cf cfVarT = r60Var.t(this);
        atomicReferenceFieldUpdater.set(this, cfVarT);
        if (d.get(this) instanceof s40) {
            return;
        }
        cfVarT.a();
        atomicReferenceFieldUpdater.set(this, zn0Var);
    }

    public final to R(boolean z, w60 w60Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        zn0 zn0Var;
        boolean z2;
        boolean zE;
        w60Var.g = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj instanceof lr;
            zn0Var = zn0.d;
            z2 = true;
            if (!z3) {
                if (!(obj instanceof s40)) {
                    z2 = false;
                    break;
                }
                s40 s40Var = (s40) obj;
                xn0 xn0VarD = s40Var.d();
                if (xn0VarD == null) {
                    g60.t(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    a0((w60) obj);
                } else {
                    if (w60Var.k()) {
                        z60 z60Var = s40Var instanceof z60 ? (z60) s40Var : null;
                        Throwable thC = z60Var != null ? z60Var.c() : null;
                        if (thC != null) {
                            if (z) {
                                w60Var.l(thC);
                            }
                            return zn0Var;
                        }
                        zE = xn0VarD.e(w60Var, 5);
                    } else {
                        zE = xn0VarD.e(w60Var, 1);
                    }
                    if (zE) {
                        break;
                    }
                }
            } else {
                lr lrVar = (lr) obj;
                if (lrVar.d) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, w60Var)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    Z(lrVar);
                }
            }
        }
        if (z2) {
            return w60Var;
        }
        if (z) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            di diVar = obj2 instanceof di ? (di) obj2 : null;
            w60Var.l(diVar != null ? diVar.a : null);
        }
        return zn0Var;
    }

    public boolean S() {
        return this instanceof n9;
    }

    public final boolean T(Object obj) {
        Object objD0;
        do {
            objD0 = d0(d.get(this), obj);
            if (objD0 == f60.k) {
                return false;
            }
            if (objD0 == f60.l) {
                return true;
            }
        } while (objD0 == f60.m);
        x(objD0);
        return true;
    }

    public final Object U(Object obj) {
        Object objD0;
        do {
            objD0 = d0(d.get(this), obj);
            if (objD0 == f60.k) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                di diVar = obj instanceof di ? (di) obj : null;
                throw new IllegalStateException(str, diVar != null ? diVar.a : null);
            }
        } while (objD0 == f60.m);
        return objD0;
    }

    public final void W(xn0 xn0Var, Throwable th) {
        xn0Var.e(new qd0(4), 4);
        Object obj = zd0.d.get(xn0Var);
        g60.t(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        ei eiVar = null;
        for (zd0 zd0VarH = (zd0) obj; !zd0VarH.equals(xn0Var); zd0VarH = zd0VarH.h()) {
            if ((zd0VarH instanceof w60) && ((w60) zd0VarH).k()) {
                try {
                    ((w60) zd0VarH).l(th);
                } catch (Throwable th2) {
                    if (eiVar != null) {
                        hm.m(eiVar, th2);
                    } else {
                        eiVar = new ei("Exception in completion handler " + zd0VarH + " for " + this, th2);
                    }
                }
            }
        }
        if (eiVar != null) {
            P(eiVar);
        }
        D(th);
    }

    public void X(Object obj) {
    }

    public void Y() {
    }

    public final void Z(lr lrVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        xn0 xn0Var = new xn0();
        Object r40Var = xn0Var;
        if (!lrVar.d) {
            r40Var = new r40(xn0Var);
        }
        do {
            atomicReferenceFieldUpdater = d;
            if (atomicReferenceFieldUpdater.compareAndSet(this, lrVar, r40Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == lrVar);
    }

    @Override // defpackage.r60
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new s60(E(), null, this);
        }
        C(cancellationException);
    }

    public final void a0(w60 w60Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        xn0 xn0Var = new xn0();
        w60Var.getClass();
        zd0.e.set(xn0Var, w60Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = zd0.d;
        atomicReferenceFieldUpdater2.set(xn0Var, w60Var);
        loop0: while (atomicReferenceFieldUpdater2.get(w60Var) == w60Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(w60Var, w60Var, xn0Var)) {
                    xn0Var.g(w60Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(w60Var) == w60Var);
        }
        zd0 zd0VarH = w60Var.h();
        do {
            atomicReferenceFieldUpdater = d;
            if (atomicReferenceFieldUpdater.compareAndSet(this, w60Var, zd0VarH)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == w60Var);
    }

    @Override // defpackage.r60
    public boolean b() {
        Object obj = d.get(this);
        return (obj instanceof s40) && ((s40) obj).b();
    }

    public final int b0(Object obj) {
        boolean z = obj instanceof lr;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        if (z) {
            if (((lr) obj).d) {
                return 0;
            }
            lr lrVar = f60.q;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lrVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            Y();
            return 1;
        }
        if (!(obj instanceof r40)) {
            return 0;
        }
        xn0 xn0Var = ((r40) obj).d;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, xn0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        Y();
        return 1;
    }

    @Override // defpackage.pl
    public final nl c(ol olVar) {
        return g60.J(this, olVar);
    }

    public final Object d0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof s40)) {
            return f60.k;
        }
        if (((obj instanceof lr) || (obj instanceof w60)) && !(obj instanceof df) && !(obj2 instanceof di)) {
            s40 s40Var = (s40) obj;
            Object t40Var = obj2 instanceof s40 ? new t40((s40) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = d;
                if (atomicReferenceFieldUpdater.compareAndSet(this, s40Var, t40Var)) {
                    X(obj2);
                    H(s40Var, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == s40Var);
            return f60.m;
        }
        s40 s40Var2 = (s40) obj;
        xn0 xn0VarN = N(s40Var2);
        if (xn0VarN == null) {
            return f60.m;
        }
        z60 z60Var = s40Var2 instanceof z60 ? (z60) s40Var2 : null;
        if (z60Var == null) {
            z60Var = new z60(xn0VarN, null);
        }
        synchronized (z60Var) {
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = z60.e;
                if (atomicIntegerFieldUpdater.get(z60Var) != 0) {
                    return f60.k;
                }
                atomicIntegerFieldUpdater.set(z60Var, 1);
                if (z60Var != s40Var2) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = d;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, s40Var2, z60Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != s40Var2) {
                            return f60.m;
                        }
                    }
                }
                boolean zE = z60Var.e();
                di diVar = obj2 instanceof di ? (di) obj2 : null;
                if (diVar != null) {
                    z60Var.a(diVar.a);
                }
                Throwable thC = zE ? null : z60Var.c();
                if (thC != null) {
                    W(xn0VarN, thC);
                }
                df dfVarV = V(xn0VarN);
                if (dfVarV != null && e0(z60Var, dfVarV, obj2)) {
                    return f60.l;
                }
                xn0VarN.e(new qd0(2), 2);
                df dfVarV2 = V(xn0VarN);
                return (dfVarV2 == null || !e0(z60Var, dfVarV2, obj2)) ? J(z60Var, obj2) : f60.l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e0(z60 z60Var, df dfVar, Object obj) {
        while (yi0.v(dfVar.h, false, new y60(this, z60Var, dfVar, obj)) == zn0.d) {
            dfVar = V(dfVar);
            if (dfVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.r60
    public final CancellationException g() {
        CancellationException cancellationException;
        Object obj = d.get(this);
        if (!(obj instanceof z60)) {
            if (obj instanceof s40) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof di)) {
                return new s60(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((di) obj).a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new s60(E(), th, this) : cancellationException;
        }
        Throwable thC = ((z60) obj).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = E();
        }
        return new s60(strConcat, thC, this);
    }

    @Override // defpackage.nl
    public final ol getKey() {
        return d2.B;
    }

    @Override // defpackage.r60
    public final boolean h() {
        int iB0;
        do {
            iB0 = b0(d.get(this));
            if (iB0 == 0) {
                return false;
            }
        } while (iB0 != 1);
        return true;
    }

    @Override // defpackage.r60
    public final to k(ex exVar) {
        return R(true, new p60(0, exVar));
    }

    @Override // defpackage.r60
    public final to p(boolean z, boolean z2, a3 a3Var) {
        return R(z2, z ? new o60(a3Var) : new p60(0, a3Var));
    }

    @Override // defpackage.pl
    public final pl q(ol olVar) {
        return g60.Q(this, olVar);
    }

    @Override // defpackage.pl
    public final Object s(Object obj, gx gxVar) {
        return gxVar.f(obj, this);
    }

    @Override // defpackage.r60
    public final cf t(a70 a70Var) {
        df dfVar = new df(a70Var);
        dfVar.g = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof lr) {
                lr lrVar = (lr) obj;
                if (lrVar.d) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, dfVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                Z(lrVar);
            } else {
                boolean z = obj instanceof s40;
                zn0 zn0Var = zn0.d;
                Throwable thC = null;
                if (!z) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    di diVar = obj2 instanceof di ? (di) obj2 : null;
                    dfVar.l(diVar != null ? diVar.a : null);
                    return zn0Var;
                }
                xn0 xn0VarD = ((s40) obj).d();
                if (xn0VarD != null) {
                    if (xn0VarD.e(dfVar, 7)) {
                        break;
                    }
                    boolean zE = xn0VarD.e(dfVar, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof z60) {
                        thC = ((z60) obj3).c();
                    } else {
                        di diVar2 = obj3 instanceof di ? (di) obj3 : null;
                        if (diVar2 != null) {
                            thC = diVar2.a;
                        }
                    }
                    dfVar.l(thC);
                    if (zE) {
                        break;
                    }
                    return zn0Var;
                }
                g60.t(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                a0((w60) obj);
            }
        }
        return dfVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + c0(d.get(this)) + '}');
        sb.append('@');
        sb.append(hm.M(this));
        return sb.toString();
    }

    @Override // defpackage.pl
    public final pl u(pl plVar) {
        return g60.R(this, plVar);
    }

    @Override // defpackage.r60
    public final Object v(il ilVar) {
        Object obj;
        ie1 ie1Var;
        do {
            obj = d.get(this);
            boolean z = obj instanceof s40;
            ie1Var = ie1.a;
            if (!z) {
                yi0.k(ilVar.m());
                return ie1Var;
            }
        } while (b0(obj) < 0);
        pd pdVar = new pd(1, f60.t(ilVar));
        pdVar.r();
        pdVar.u(new ld(2, yi0.v(this, true, new bf(pdVar, 1))));
        Object objQ = pdVar.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        if (objQ != coroutineSingletons) {
            objQ = ie1Var;
        }
        return objQ == coroutineSingletons ? objQ : ie1Var;
    }

    public void x(Object obj) {
    }

    public void z(Object obj) {
        x(obj);
    }
}

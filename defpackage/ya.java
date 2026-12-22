package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class ya implements tg1 {
    public Object d = cb.p;
    public pd e;
    public final /* synthetic */ ab f;

    public ya(ab abVar) {
        this.f = abVar;
    }

    @Override // defpackage.tg1
    public final void a(s11 s11Var, int i) {
        pd pdVar = this.e;
        if (pdVar != null) {
            pdVar.a(s11Var, i);
        }
    }

    public final Object b(il ilVar) throws Throwable {
        ye yeVar;
        Object obj;
        ye yeVar2;
        boolean z = false;
        byte b = 0;
        byte b2 = 0;
        Object obj2 = this.d;
        if (obj2 != cb.p && obj2 != cb.l) {
            z = true;
            break;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ab.k;
        ab abVar = this.f;
        ye yeVar3 = (ye) atomicReferenceFieldUpdater.get(abVar);
        while (true) {
            abVar.getClass();
            if (abVar.v(ab.f.get(abVar), true)) {
                this.d = cb.l;
                Throwable thQ = abVar.q();
                if (thQ == null) {
                    break;
                }
                int i = f71.a;
                throw thQ;
            }
            long andIncrement = ab.g.getAndIncrement(abVar);
            long j = cb.b;
            long j2 = andIncrement / j;
            int i2 = (int) (andIncrement % j);
            if (yeVar3.c != j2) {
                ye yeVarP = abVar.p(j2, yeVar3);
                if (yeVarP == null) {
                    continue;
                } else {
                    yeVar = yeVarP;
                }
            } else {
                yeVar = yeVar3;
            }
            Object objD = abVar.D(yeVar, i2, andIncrement, null);
            jr jrVar = cb.m;
            if (objD == jrVar) {
                throw new IllegalStateException("unreachable");
            }
            jr jrVar2 = cb.o;
            if (objD != jrVar2) {
                if (objD != cb.n) {
                    yeVar.a();
                    this.d = objD;
                    z = true;
                    break;
                }
                ab abVar2 = this.f;
                pd pdVarO = hm.O(f60.t(ilVar));
                try {
                    this.e = pdVarO;
                    s11 s11Var = yeVar;
                    Object objD2 = abVar2.D(yeVar, i2, andIncrement, this);
                    if (objD2 != jrVar) {
                        hx xaVar = null;
                        ex exVar = abVar2.e;
                        if (objD2 == jrVar2) {
                            if (andIncrement < abVar2.t()) {
                                s11Var.a();
                            }
                            ye yeVar4 = (ye) ab.k.get(abVar2);
                            while (true) {
                                if (abVar2.v(ab.f.get(abVar2), true)) {
                                    pd pdVar = this.e;
                                    g60.s(pdVar);
                                    this.e = null;
                                    this.d = cb.l;
                                    Throwable thQ2 = abVar.q();
                                    if (thQ2 != null) {
                                        pdVar.o(k2.m(thQ2));
                                        break;
                                    }
                                    pdVar.o(Boolean.FALSE);
                                    break;
                                }
                                long andIncrement2 = ab.g.getAndIncrement(abVar2);
                                long j3 = cb.b;
                                long j4 = andIncrement2 / j3;
                                int i3 = (int) (andIncrement2 % j3);
                                if (yeVar4.c != j4) {
                                    ye yeVarP2 = abVar2.p(j4, yeVar4);
                                    if (yeVarP2 != null) {
                                        yeVar2 = yeVarP2;
                                    }
                                } else {
                                    yeVar2 = yeVar4;
                                }
                                Object objD3 = abVar2.D(yeVar2, i3, andIncrement2, this);
                                if (objD3 == cb.m) {
                                    a(yeVar2, i3);
                                    break;
                                }
                                if (objD3 == cb.o) {
                                    if (andIncrement2 < abVar2.t()) {
                                        yeVar2.a();
                                    }
                                    yeVar4 = yeVar2;
                                } else {
                                    if (objD3 == cb.n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    yeVar2.a();
                                    this.d = objD3;
                                    this.e = null;
                                    obj = Boolean.TRUE;
                                    if (exVar != null) {
                                        xaVar = new xa(b2 == true ? 1 : 0, exVar, objD3);
                                    }
                                }
                            }
                        } else {
                            s11Var.a();
                            this.d = objD2;
                            this.e = null;
                            obj = Boolean.TRUE;
                            if (exVar != null) {
                                xaVar = new xa(b == true ? 1 : 0, exVar, objD2);
                            }
                        }
                        pdVarO.w(obj, xaVar);
                        break;
                    }
                    a(s11Var, i2);
                    return pdVarO.q();
                } catch (Throwable th) {
                    pdVarO.A();
                    throw th;
                }
            }
            if (andIncrement < abVar.t()) {
                yeVar.a();
            }
            yeVar3 = yeVar;
        }
        return Boolean.valueOf(z);
    }

    public final Object c() throws Throwable {
        Object obj = this.d;
        jr jrVar = cb.p;
        if (obj == jrVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.d = jrVar;
        if (obj != cb.l) {
            return obj;
        }
        Throwable thR = this.f.r();
        int i = f71.a;
        throw thR;
    }
}

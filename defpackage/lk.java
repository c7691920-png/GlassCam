package defpackage;

import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class lk extends ab {
    public final BufferOverflow o;

    public lk(int i, BufferOverflow bufferOverflow, ex exVar) {
        super(i, exVar);
        this.o = bufferOverflow;
        if (bufferOverflow != BufferOverflow.d) {
            if (i < 1) {
                throw new IllegalArgumentException(z1.m("Buffered channel capacity must be at least 1, but ", i, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + bw0.a(ab.class).b() + " instead").toString());
        }
    }

    public final Object G(Object obj, boolean z) {
        ye yeVar;
        ex exVar;
        ei eiVarJ;
        BufferOverflow bufferOverflow = BufferOverflow.f;
        ie1 ie1Var = ie1.a;
        if (this.o == bufferOverflow) {
            Object objN = super.n(obj);
            if (!(objN instanceof xe) || (objN instanceof we)) {
                return objN;
            }
            if (!z || (exVar = this.e) == null || (eiVarJ = k2.j(exVar, obj, null)) == null) {
                return ie1Var;
            }
            throw eiVarJ;
        }
        ir irVar = cb.d;
        ye yeVar2 = (ye) ab.j.get(this);
        while (true) {
            long andIncrement = ab.f.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i = cb.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (yeVar2.c != j3) {
                ye yeVarB = ab.b(this, j3, yeVar2);
                if (yeVarB != null) {
                    yeVar = yeVarB;
                } else if (zV) {
                    return new we(s());
                }
            } else {
                yeVar = yeVar2;
            }
            int iE = ab.e(this, yeVar, i2, obj, j, irVar, zV);
            if (iE == 0) {
                yeVar.a();
                return ie1Var;
            }
            if (iE == 1) {
                return ie1Var;
            }
            if (iE == 2) {
                if (zV) {
                    yeVar.h();
                    return new we(s());
                }
                tg1 tg1Var = irVar instanceof tg1 ? (tg1) irVar : null;
                if (tg1Var != null) {
                    tg1Var.a(yeVar, i2 + i);
                }
                m((yeVar.c * j2) + ((long) i2));
                return ie1Var;
            }
            if (iE == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iE == 4) {
                if (j < ab.g.get(this)) {
                    yeVar.a();
                }
                return new we(s());
            }
            if (iE == 5) {
                yeVar.a();
            }
            yeVar2 = yeVar;
        }
    }

    @Override // defpackage.ab, defpackage.o21
    public final Object f(hl hlVar, Object obj) throws Throwable {
        ei eiVarJ;
        if (!(G(obj, true) instanceof we)) {
            return ie1.a;
        }
        ex exVar = this.e;
        if (exVar == null || (eiVarJ = k2.j(exVar, obj, null)) == null) {
            throw s();
        }
        hm.m(eiVarJ, s());
        throw eiVarJ;
    }

    @Override // defpackage.ab, defpackage.o21
    public final Object n(Object obj) {
        return G(obj, false);
    }

    @Override // defpackage.ab
    public final boolean w() {
        return this.o == BufferOverflow.e;
    }
}

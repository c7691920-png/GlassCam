package defpackage;

import androidx.compose.foundation.gestures.Orientation;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class dl extends ok0 implements y70, zj {
    public Orientation q;
    public final p11 r;
    public boolean s;
    public oa t;
    public a80 v;
    public vv0 w;
    public boolean x;
    public boolean z;
    public final fa u = new fa(0);
    public long y = 0;

    public dl(Orientation orientation, p11 p11Var, boolean z, oa oaVar) {
        this.q = orientation;
        this.r = p11Var;
        this.s = z;
        this.t = oaVar;
    }

    public static final float y0(dl dlVar, oa oaVar) {
        vv0 vv0Var;
        float fA;
        int iCompare;
        if (z50.a(dlVar.y, 0L)) {
            return 0.0f;
        }
        lm0 lm0Var = dlVar.u.a;
        int i = lm0Var.f;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = lm0Var.d;
            vv0Var = null;
            do {
                vv0 vv0Var2 = (vv0) ((al) objArr[i2]).a.a();
                if (vv0Var2 != null) {
                    long jA = go0.a(vv0Var2.c(), vv0Var2.b());
                    long jI0 = wi0.i0(dlVar.y);
                    int iOrdinal = dlVar.q.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(g41.b(jA), g41.b(jI0));
                    } else {
                        if (iOrdinal != 1) {
                            throw new ei();
                        }
                        iCompare = Float.compare(g41.d(jA), g41.d(jI0));
                    }
                    if (iCompare > 0) {
                        if (vv0Var != null) {
                            break;
                        }
                        vv0Var = vv0Var2;
                        break;
                    }
                    vv0Var = vv0Var2;
                    i2--;
                } else {
                    i2--;
                }
            } while (i2 >= 0);
        } else {
            vv0Var = null;
        }
        if (vv0Var == null) {
            vv0 vv0VarZ0 = dlVar.x ? dlVar.z0() : null;
            if (vv0VarZ0 == null) {
                return 0.0f;
            }
            vv0Var = vv0VarZ0;
        }
        long jI1 = wi0.i0(dlVar.y);
        int iOrdinal2 = dlVar.q.ordinal();
        if (iOrdinal2 == 0) {
            float f = vv0Var.d;
            float f2 = vv0Var.b;
            fA = oaVar.a(f2, f - f2, g41.b(jI1));
        } else {
            if (iOrdinal2 != 1) {
                throw new ei();
            }
            float f3 = vv0Var.c;
            float f4 = vv0Var.a;
            fA = oaVar.a(f4, f3 - f4, g41.d(jI1));
        }
        return fA;
    }

    public final boolean A0(vv0 vv0Var, long j) {
        long jC0 = C0(vv0Var, j);
        return Math.abs(io0.d(jC0)) <= 0.5f && Math.abs(io0.e(jC0)) <= 0.5f;
    }

    public final void B0() {
        oa oaVar = this.t;
        if (oaVar == null) {
            oaVar = (oa) od1.B(this, qa.a);
        }
        if (this.z) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        yi0.y(m0(), null, CoroutineStart.g, new cl(this, new se1(oaVar.b()), oaVar, null), 1);
    }

    public final long C0(vv0 vv0Var, long j) {
        long jI0 = wi0.i0(j);
        int iOrdinal = this.q.ordinal();
        if (iOrdinal == 0) {
            oa oaVar = this.t;
            if (oaVar == null) {
                oaVar = (oa) od1.B(this, qa.a);
            }
            float f = vv0Var.d;
            float f2 = vv0Var.b;
            return wk0.a(0.0f, oaVar.a(f2, f - f2, g41.b(jI0)));
        }
        if (iOrdinal != 1) {
            throw new ei();
        }
        oa oaVar2 = this.t;
        if (oaVar2 == null) {
            oaVar2 = (oa) od1.B(this, qa.a);
        }
        float f3 = vv0Var.c;
        float f4 = vv0Var.a;
        return wk0.a(oaVar2.a(f4, f3 - f4, g41.d(jI0)), 0.0f);
    }

    @Override // defpackage.ok0
    public final boolean n0() {
        return false;
    }

    @Override // defpackage.y70
    public final void y(long j) {
        int iA;
        vv0 vv0VarZ0;
        long j2 = this.y;
        this.y = j;
        int iOrdinal = this.q.ordinal();
        if (iOrdinal == 0) {
            iA = g60.A((int) (j & 4294967295L), (int) (4294967295L & j2));
        } else {
            if (iOrdinal != 1) {
                throw new ei();
            }
            iA = g60.A((int) (j >> 32), (int) (j2 >> 32));
        }
        if (iA < 0 && (vv0VarZ0 = z0()) != null) {
            vv0 vv0Var = this.w;
            if (vv0Var == null) {
                vv0Var = vv0VarZ0;
            }
            if (!this.z && !this.x && A0(vv0Var, j2) && !A0(vv0VarZ0, j)) {
                this.x = true;
                B0();
            }
            this.w = vv0VarZ0;
        }
    }

    public final vv0 z0() {
        if (!this.p) {
            return null;
        }
        un0 un0VarT = g60.T(this);
        a80 a80Var = this.v;
        if (a80Var != null) {
            if (!a80Var.j()) {
                a80Var = null;
            }
            if (a80Var != null) {
                return un0VarT.q(a80Var, false);
            }
        }
        return null;
    }
}

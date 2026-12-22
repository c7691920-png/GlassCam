package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class o4 implements tq0 {
    public io0 d;
    public final uq e;
    public final qr0 f;
    public final boolean g;
    public boolean h;
    public long i;
    public nt0 j;
    public final pk0 k;

    public o4(Context context, rq0 rq0Var) {
        uq uqVar = new uq(context, wi0.d0(rq0Var.a));
        this.e = uqVar;
        ie1 ie1Var = ie1.a;
        this.f = wk0.E(ie1Var, d2.G);
        this.g = true;
        this.i = 0L;
        n4 n4Var = new n4(this, null);
        jt0 jt0Var = a91.a;
        this.k = new SuspendPointerInputElement(ie1Var, null, n4Var, 6).h(Build.VERSION.SDK_INT >= 31 ? new kq(this, uqVar) : new kq(this, uqVar, rq0Var));
    }

    public final void a() {
        boolean zIsFinished;
        uq uqVar = this.e;
        EdgeEffect edgeEffect = uqVar.d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = uqVar.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = uqVar.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = uqVar.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            c();
        }
    }

    public final long b() {
        io0 io0Var = this.d;
        long jF = io0Var != null ? io0Var.a : go0.f(this.i);
        return wk0.a(io0.d(jF) / g41.d(this.i), io0.e(jF) / g41.b(this.i));
    }

    public final void c() {
        if (this.g) {
            this.f.setValue(ie1.a);
        }
    }

    public final float d(long j) {
        float fD = io0.d(b());
        float fE = io0.e(j) / g41.b(this.i);
        EdgeEffect edgeEffectB = this.e.b();
        float fC = -fE;
        float f = 1 - fD;
        int i = Build.VERSION.SDK_INT;
        n7 n7Var = n7.a;
        if (i >= 31) {
            fC = n7Var.c(edgeEffectB, fC, f);
        } else {
            edgeEffectB.onPull(fC, f);
        }
        return (i >= 31 ? n7Var.b(edgeEffectB) : 0.0f) == 0.0f ? g41.b(this.i) * (-fC) : io0.e(j);
    }

    public final float e(long j) {
        float fE = io0.e(b());
        float fD = io0.d(j) / g41.d(this.i);
        EdgeEffect edgeEffectC = this.e.c();
        float f = 1 - fE;
        int i = Build.VERSION.SDK_INT;
        n7 n7Var = n7.a;
        if (i >= 31) {
            fD = n7Var.c(edgeEffectC, fD, f);
        } else {
            edgeEffectC.onPull(fD, f);
        }
        return (i >= 31 ? n7Var.b(edgeEffectC) : 0.0f) == 0.0f ? g41.d(this.i) * fD : io0.d(j);
    }

    public final float f(long j) {
        float fE = io0.e(b());
        float fD = io0.d(j) / g41.d(this.i);
        EdgeEffect edgeEffectD = this.e.d();
        float fC = -fD;
        int i = Build.VERSION.SDK_INT;
        n7 n7Var = n7.a;
        if (i >= 31) {
            fC = n7Var.c(edgeEffectD, fC, fE);
        } else {
            edgeEffectD.onPull(fC, fE);
        }
        return (i >= 31 ? n7Var.b(edgeEffectD) : 0.0f) == 0.0f ? g41.d(this.i) * (-fC) : io0.d(j);
    }

    public final float g(long j) {
        float fD = io0.d(b());
        float fE = io0.e(j) / g41.b(this.i);
        EdgeEffect edgeEffectE = this.e.e();
        int i = Build.VERSION.SDK_INT;
        n7 n7Var = n7.a;
        if (i >= 31) {
            fE = n7Var.c(edgeEffectE, fE, fD);
        } else {
            edgeEffectE.onPull(fE, fD);
        }
        return (i >= 31 ? n7Var.b(edgeEffectE) : 0.0f) == 0.0f ? g41.b(this.i) * fE : io0.e(j);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    @Override // defpackage.tq0
    public final long h(long j, int i, h2 h2Var) {
        float fD;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (g41.e(this.i)) {
            h2Var.getClass();
            p11 p11Var = (p11) h2Var.f;
            return new io0(p11.a(p11Var, p11Var.h, j, p11Var.g)).a;
        }
        boolean z5 = this.h;
        boolean z6 = true;
        uq uqVar = this.e;
        if (!z5) {
            if (uq.g(uqVar.f)) {
                e(0L);
            }
            if (uq.g(uqVar.g)) {
                f(0L);
            }
            if (uq.g(uqVar.d)) {
                g(0L);
            }
            if (uq.g(uqVar.e)) {
                d(0L);
            }
            this.h = true;
        }
        if (io0.e(j) == 0.0f) {
            fD = 0.0f;
        } else if (uq.g(uqVar.d)) {
            fD = g(j);
            if (!uq.g(uqVar.d)) {
                uqVar.e().onRelease();
            }
        } else if (uq.g(uqVar.e)) {
            fD = d(j);
            if (!uq.g(uqVar.e)) {
                uqVar.b().onRelease();
            }
        } else {
            fD = 0.0f;
        }
        if (io0.d(j) == 0.0f) {
            f = 0.0f;
        } else if (uq.g(uqVar.f)) {
            f = e(j);
            if (!uq.g(uqVar.f)) {
                uqVar.c().onRelease();
            }
        } else if (uq.g(uqVar.g)) {
            f = f(j);
            if (!uq.g(uqVar.g)) {
                uqVar.d().onRelease();
            }
        } else {
            f = 0.0f;
        }
        long jA = wk0.a(f, fD);
        if (!io0.b(jA, 0L)) {
            c();
        }
        long jG = io0.g(j, jA);
        h2Var.getClass();
        p11 p11Var2 = (p11) h2Var.f;
        long j2 = new io0(p11.a(p11Var2, p11Var2.h, jG, p11Var2.g)).a;
        long jG2 = io0.g(jG, j2);
        if (i != 1) {
            z = false;
        } else {
            if (io0.d(jG2) > 0.5f) {
                e(jG2);
            } else {
                if (io0.d(jG2) < -0.5f) {
                    f(jG2);
                } else {
                    z3 = false;
                }
                if (io0.e(jG2) > 0.5f) {
                    g(jG2);
                } else {
                    if (io0.e(jG2) < -0.5f) {
                        d(jG2);
                    } else {
                        z4 = false;
                    }
                    if (!z3 || z4) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            }
            z3 = true;
            if (io0.e(jG2) > 0.5f) {
                g(jG2);
            } else {
                if (io0.e(jG2) < -0.5f) {
                    d(jG2);
                } else {
                    z4 = false;
                }
                if (z3) {
                }
                z = true;
            }
            z4 = true;
            if (z3) {
            }
            z = true;
        }
        if (!uq.f(uqVar.f) || io0.d(j) >= 0.0f) {
            z2 = false;
        } else {
            EdgeEffect edgeEffectC = uqVar.c();
            float fD2 = io0.d(j);
            if (edgeEffectC instanceof b30) {
                b30 b30Var = (b30) edgeEffectC;
                float f2 = b30Var.b + fD2;
                b30Var.b = f2;
                if (Math.abs(f2) > b30Var.a) {
                    b30Var.onRelease();
                }
            } else {
                edgeEffectC.onRelease();
            }
            z2 = !uq.f(uqVar.f);
        }
        if (uq.f(uqVar.g) && io0.d(j) > 0.0f) {
            EdgeEffect edgeEffectD = uqVar.d();
            float fD3 = io0.d(j);
            if (edgeEffectD instanceof b30) {
                b30 b30Var2 = (b30) edgeEffectD;
                float f3 = b30Var2.b + fD3;
                b30Var2.b = f3;
                if (Math.abs(f3) > b30Var2.a) {
                    b30Var2.onRelease();
                }
            } else {
                edgeEffectD.onRelease();
            }
            z2 = z2 || !uq.f(uqVar.g);
        }
        if (uq.f(uqVar.d) && io0.e(j) < 0.0f) {
            EdgeEffect edgeEffectE = uqVar.e();
            float fE = io0.e(j);
            if (edgeEffectE instanceof b30) {
                b30 b30Var3 = (b30) edgeEffectE;
                float f4 = b30Var3.b + fE;
                b30Var3.b = f4;
                if (Math.abs(f4) > b30Var3.a) {
                    b30Var3.onRelease();
                }
            } else {
                edgeEffectE.onRelease();
            }
            z2 = z2 || !uq.f(uqVar.d);
        }
        if (uq.f(uqVar.e) && io0.e(j) > 0.0f) {
            EdgeEffect edgeEffectB = uqVar.b();
            float fE2 = io0.e(j);
            if (edgeEffectB instanceof b30) {
                b30 b30Var4 = (b30) edgeEffectB;
                float f5 = b30Var4.b + fE2;
                b30Var4.b = f5;
                if (Math.abs(f5) > b30Var4.a) {
                    b30Var4.onRelease();
                }
            } else {
                edgeEffectB.onRelease();
            }
            z2 = z2 || !uq.f(uqVar.e);
        }
        if (!z2 && !z) {
            z6 = false;
        }
        if (z6) {
            c();
        }
        return io0.h(jA, j2);
    }

    @Override // defpackage.tq0
    public final pk0 i() {
        return this.k;
    }

    public final void j(long j) {
        boolean zA = g41.a(this.i, 0L);
        boolean zA2 = g41.a(j, this.i);
        this.i = j;
        if (!zA2) {
            long jL = wi0.l(yi0.C(g41.d(j)), yi0.C(g41.b(j)));
            uq uqVar = this.e;
            uqVar.c = jL;
            EdgeEffect edgeEffect = uqVar.d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jL >> 32), (int) (jL & 4294967295L));
            }
            EdgeEffect edgeEffect2 = uqVar.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jL >> 32), (int) (jL & 4294967295L));
            }
            EdgeEffect edgeEffect3 = uqVar.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jL & 4294967295L), (int) (jL >> 32));
            }
            EdgeEffect edgeEffect4 = uqVar.g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jL & 4294967295L), (int) (jL >> 32));
            }
            EdgeEffect edgeEffect5 = uqVar.h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jL >> 32), (int) (jL & 4294967295L));
            }
            EdgeEffect edgeEffect6 = uqVar.i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jL >> 32), (int) (jL & 4294967295L));
            }
            EdgeEffect edgeEffect7 = uqVar.j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jL & 4294967295L), (int) (jL >> 32));
            }
            EdgeEffect edgeEffect8 = uqVar.k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (jL & 4294967295L), (int) (jL >> 32));
            }
        }
        if (zA || zA2) {
            return;
        }
        c();
        a();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:112:0x0212  */
    /* JADX WARN: Code duplicated, block: B:78:0x017a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c6  */
    @Override // defpackage.tq0
    public final Object l(long j, n11 n11Var, hl hlVar) {
        l4 l4Var;
        float fB;
        float fC;
        long jD;
        o4 o4Var;
        long jD2;
        float fB2;
        uq uqVar;
        EdgeEffect edgeEffectD;
        int i;
        EdgeEffect edgeEffectB;
        int i2;
        EdgeEffect edgeEffectE;
        int iC;
        EdgeEffect edgeEffectC;
        int iC2;
        if (hlVar instanceof l4) {
            l4Var = (l4) hlVar;
            int i3 = l4Var.k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                l4Var.k = i3 - Integer.MIN_VALUE;
            } else {
                l4Var = new l4(this, (il) hlVar);
            }
        } else {
            l4Var = new l4(this, (il) hlVar);
        }
        Object objK = l4Var.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.d;
        int i4 = l4Var.k;
        ie1 ie1Var = ie1.a;
        if (i4 != 0) {
            if (i4 == 1) {
                k2.B(objK);
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jD = l4Var.h;
            o4Var = l4Var.g;
            k2.B(objK);
            jD2 = cf1.d(jD, ((cf1) objK).a);
            o4Var.h = false;
            fB2 = cf1.b(jD2);
            uqVar = o4Var.e;
            if (fB2 > 0.0f) {
                edgeEffectC = uqVar.c();
                iC2 = yi0.C(cf1.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectC.isFinished()) {
                    edgeEffectC.onAbsorb(iC2);
                }
            } else if (cf1.b(jD2) < 0.0f) {
                edgeEffectD = uqVar.d();
                i = -yi0.C(cf1.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectD.isFinished()) {
                    edgeEffectD.onAbsorb(i);
                }
            }
            if (cf1.c(jD2) > 0.0f) {
                edgeEffectE = uqVar.e();
                iC = yi0.C(cf1.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectE.isFinished()) {
                    edgeEffectE.onAbsorb(iC);
                }
            } else if (cf1.c(jD2) < 0.0f) {
                edgeEffectB = uqVar.b();
                i2 = -yi0.C(cf1.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectB.isFinished()) {
                    edgeEffectB.onAbsorb(i2);
                }
            }
            if (jD2 != 0) {
                o4Var.c();
            }
            o4Var.a();
            return ie1Var;
        }
        k2.B(objK);
        if (g41.e(this.i)) {
            l4Var.k = 1;
            n11Var.getClass();
            n11 n11Var2 = new n11(n11Var.k, l4Var);
            n11Var2.j = j;
            return n11Var2.k(ie1Var) == coroutineSingletons ? coroutineSingletons : ie1Var;
        }
        float fB3 = cf1.b(j);
        uq uqVar2 = this.e;
        if (fB3 > 0.0f && uq.g(uqVar2.f)) {
            EdgeEffect edgeEffectC2 = uqVar2.c();
            int iC3 = yi0.C(cf1.b(j));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectC2.isFinished()) {
                edgeEffectC2.onAbsorb(iC3);
            }
            fB = cf1.b(j);
        } else if (cf1.b(j) >= 0.0f || !uq.g(uqVar2.g)) {
            fB = 0.0f;
        } else {
            EdgeEffect edgeEffectD2 = uqVar2.d();
            int i5 = -yi0.C(cf1.b(j));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectD2.isFinished()) {
                edgeEffectD2.onAbsorb(i5);
            }
            fB = cf1.b(j);
        }
        if (cf1.c(j) > 0.0f && uq.g(uqVar2.d)) {
            EdgeEffect edgeEffectE2 = uqVar2.e();
            int iC4 = yi0.C(cf1.c(j));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectE2.isFinished()) {
                edgeEffectE2.onAbsorb(iC4);
            }
            fC = cf1.c(j);
        } else if (cf1.c(j) >= 0.0f || !uq.g(uqVar2.e)) {
            fC = 0.0f;
        } else {
            EdgeEffect edgeEffectB2 = uqVar2.b();
            int i6 = -yi0.C(cf1.c(j));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectB2.isFinished()) {
                edgeEffectB2.onAbsorb(i6);
            }
            fC = cf1.c(j);
        }
        long jB = k2.b(fB, fC);
        if (jB != 0) {
            c();
        }
        jD = cf1.d(j, jB);
        l4Var.g = this;
        l4Var.h = jD;
        l4Var.k = 2;
        n11Var.getClass();
        n11 n11Var3 = new n11(n11Var.k, l4Var);
        n11Var3.j = jD;
        objK = n11Var3.k(ie1Var);
        if (objK == coroutineSingletons) {
            return coroutineSingletons;
        }
        o4Var = this;
        jD2 = cf1.d(jD, ((cf1) objK).a);
        o4Var.h = false;
        fB2 = cf1.b(jD2);
        uqVar = o4Var.e;
        if (fB2 > 0.0f) {
            edgeEffectC = uqVar.c();
            iC2 = yi0.C(cf1.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectC.onAbsorb(iC2);
            } else {
                edgeEffectC.onAbsorb(iC2);
            }
        } else if (cf1.b(jD2) < 0.0f) {
            edgeEffectD = uqVar.d();
            i = -yi0.C(cf1.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectD.onAbsorb(i);
            } else {
                edgeEffectD.onAbsorb(i);
            }
        }
        if (cf1.c(jD2) > 0.0f) {
            edgeEffectE = uqVar.e();
            iC = yi0.C(cf1.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectE.onAbsorb(iC);
            } else {
                edgeEffectE.onAbsorb(iC);
            }
        } else if (cf1.c(jD2) < 0.0f) {
            edgeEffectB = uqVar.b();
            i2 = -yi0.C(cf1.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectB.onAbsorb(i2);
            } else {
                edgeEffectB.onAbsorb(i2);
            }
        }
        if (jD2 != 0) {
            o4Var.c();
        }
        o4Var.a();
        return ie1Var;
    }

    @Override // defpackage.tq0
    public final boolean m() {
        uq uqVar = this.e;
        EdgeEffect edgeEffect = uqVar.d;
        n7 n7Var = n7.a;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? n7Var.b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = uqVar.e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? n7Var.b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = uqVar.f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? n7Var.b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = uqVar.g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? n7Var.b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }
}

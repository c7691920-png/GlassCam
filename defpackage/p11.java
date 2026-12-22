package defpackage;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.a;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class p11 {
    public h11 a;
    public tq0 b;
    public um c;
    public Orientation d;
    public boolean e;
    public dn0 f;
    public int g = 1;
    public m01 h = a.a;
    public final m11 i = new m11(this);
    public final h2 j = new h2(26, this);

    public p11(h11 h11Var, tq0 tq0Var, um umVar, Orientation orientation, boolean z, dn0 dn0Var) {
        this.a = h11Var;
        this.b = tq0Var;
        this.c = umVar;
        this.d = orientation;
        this.e = z;
        this.f = dn0Var;
    }

    public static final long a(p11 p11Var, m01 m01Var, long j, int i) {
        hn0 hn0Var = p11Var.f.a;
        hn0 hn0Var2 = null;
        hn0 hn0Var3 = (hn0Var == null || !hn0Var.p) ? null : (hn0) go0.d(hn0Var);
        long jG = 0;
        long jO = hn0Var3 != null ? hn0Var3.o(j, i) : 0L;
        long jG2 = io0.g(j, jO);
        long jD = p11Var.d(p11Var.g(m01Var.a(p11Var.f(p11Var.d(io0.a(jG2, p11Var.d == Orientation.e ? 1 : 2))))));
        long jG3 = io0.g(jG2, jD);
        hn0 hn0Var4 = p11Var.f.a;
        if (hn0Var4 != null && hn0Var4.p) {
            hn0Var2 = (hn0) go0.d(hn0Var4);
        }
        hn0 hn0Var5 = hn0Var2;
        if (hn0Var5 != null) {
            jG = hn0Var5.G(jD, jG3, i);
        }
        return io0.h(io0.h(jO, jD), jG);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, il ilVar) {
        j11 j11Var;
        zv0 zv0Var;
        if (ilVar instanceof j11) {
            j11Var = (j11) ilVar;
            int i = j11Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                j11Var.j = i - Integer.MIN_VALUE;
            } else {
                j11Var = new j11(this, ilVar);
            }
        } else {
            j11Var = new j11(this, ilVar);
        }
        Object obj = j11Var.h;
        Object obj2 = CoroutineSingletons.d;
        int i2 = j11Var.j;
        if (i2 == 0) {
            k2.B(obj);
            zv0 zv0Var2 = new zv0();
            zv0Var2.d = j;
            MutatePriority mutatePriority = MutatePriority.d;
            gx l11Var = new l11(this, zv0Var2, j, null);
            j11Var.g = zv0Var2;
            j11Var.j = 1;
            if (e(mutatePriority, l11Var, j11Var) == obj2) {
                return obj2;
            }
            zv0Var = zv0Var2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zv0Var = j11Var.g;
            k2.B(obj);
        }
        return new cf1(zv0Var.d);
    }

    public final float c(float f) {
        return this.e ? f * (-1) : f;
    }

    public final long d(long j) {
        return this.e ? io0.i(-1.0f, j) : j;
    }

    public final Object e(MutatePriority mutatePriority, gx gxVar, il ilVar) {
        Object objA = this.a.a(mutatePriority, new o11(this, gxVar, null), ilVar);
        return objA == CoroutineSingletons.d ? objA : ie1.a;
    }

    public final float f(long j) {
        return this.d == Orientation.e ? io0.d(j) : io0.e(j);
    }

    public final long g(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        return this.d == Orientation.e ? wk0.a(f, 0.0f) : wk0.a(0.0f, f);
    }
}

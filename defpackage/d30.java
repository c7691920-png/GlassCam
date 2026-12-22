package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class d30 {
    public final e30 a;
    public Outline f;
    public float j;
    public oq0 k;
    public h5 l;
    public h5 m;
    public boolean n;
    public a5 o;
    public int p;
    public boolean r;
    public long s;
    public long t;
    public long u;
    public boolean v;
    public RectF w;
    public rn b = f60.j;
    public LayoutDirection c = LayoutDirection.d;
    public s70 d = i1.H;
    public final h2 e = new h2(13, this);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final ef q = new ef();

    static {
        int i = v70.a;
        int i2 = v70.a;
    }

    public d30(e30 e30Var) {
        this.a = e30Var;
        e30Var.J(false);
        this.s = 0L;
        this.t = 0L;
        this.u = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.g) {
            boolean z = this.v;
            e30 e30Var = this.a;
            Outline outline2 = null;
            if (z || e30Var.y() > 0.0f) {
                h5 h5Var = this.l;
                if (h5Var != null) {
                    RectF rectF = this.w;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.w = rectF;
                    }
                    Path path = h5Var.a;
                    path.computeBounds(rectF, false);
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || path.isConvex()) {
                        outline = this.f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f = outline;
                        }
                        if (i >= 30) {
                            qq0.a.a(outline, h5Var);
                        } else {
                            outline.setConvexPath(path);
                        }
                        this.n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.n = true;
                        outline = null;
                    }
                    this.l = h5Var;
                    if (outline != null) {
                        outline.setAlpha(e30Var.a());
                        outline2 = outline;
                    }
                    e30Var.z(outline2, wi0.l(Math.round(rectF.width()), Math.round(rectF.height())));
                    if (this.n && this.v) {
                        e30Var.J(false);
                        e30Var.o();
                    } else {
                        e30Var.J(this.v);
                    }
                } else {
                    e30Var.J(this.v);
                    Outline outline4 = this.f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f = outline4;
                    }
                    long jI0 = wi0.i0(this.t);
                    long j = this.h;
                    long j2 = this.i;
                    long j3 = j2 == 9205357640488583168L ? jI0 : j2;
                    outline4.setRoundRect(Math.round(io0.d(j)), Math.round(io0.e(j)), Math.round(g41.d(j3) + io0.d(j)), Math.round(g41.b(j3) + io0.e(j)), this.j);
                    outline4.setAlpha(e30Var.a());
                    e30Var.z(outline4, (((long) Math.round(g41.b(j3))) & 4294967295L) | (((long) Math.round(g41.d(j3))) << 32));
                }
            } else {
                e30Var.J(false);
                e30Var.z(null, 0L);
            }
        }
        this.g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[LOOP:0: B:14:0x0027->B:24:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EDGE_INSN: B:29:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:14:0x0027->B:24:0x005e], SYNTHETIC] */
    public final void b() {
        if (this.r && this.p == 0) {
            ef efVar = this.q;
            d30 d30Var = (d30) efVar.b;
            if (d30Var != null) {
                d30Var.d();
                efVar.b = null;
            }
            em0 em0Var = (em0) efVar.d;
            if (em0Var != null) {
                Object[] objArr = em0Var.b;
                long[] jArr = em0Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ((d30) objArr[(i << 3) + i3]).d();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                em0Var.b();
            }
            this.a.o();
        }
    }

    public final oq0 c() {
        oq0 mq0Var;
        oq0 oq0Var = this.k;
        h5 h5Var = this.l;
        if (oq0Var != null) {
            return oq0Var;
        }
        if (h5Var != null) {
            lq0 lq0Var = new lq0(h5Var);
            this.k = lq0Var;
            return lq0Var;
        }
        long jI0 = wi0.i0(this.t);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            jI0 = j2;
        }
        float fD = io0.d(j);
        float fE = io0.e(j);
        float fD2 = g41.d(jI0) + fD;
        float fB = g41.b(jI0) + fE;
        float f = this.j;
        if (f > 0.0f) {
            long jC = f60.c(f, f);
            long jC2 = f60.c(ll.b(jC), ll.c(jC));
            mq0Var = new nq0(new my0(fD, fE, fD2, fB, jC2, jC2, jC2, jC2));
        } else {
            mq0Var = new mq0(new vv0(fD, fE, fD2, fB));
        }
        this.k = mq0Var;
        return mq0Var;
    }

    public final void d() {
        this.p--;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[LOOP:0: B:20:0x005b->B:30:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[EDGE_INSN: B:34:0x0093->B:31:0x0093 BREAK  A[LOOP:0: B:20:0x005b->B:30:0x0091], SYNTHETIC] */
    public final void e() {
        ef efVar = this.q;
        efVar.c = (d30) efVar.b;
        em0 em0Var = (em0) efVar.d;
        if (em0Var != null && em0Var.h()) {
            em0 em0Var2 = (em0) efVar.e;
            if (em0Var2 == null) {
                int i = b01.a;
                em0Var2 = new em0();
                efVar.e = em0Var2;
            }
            em0Var2.i(em0Var);
            em0Var.b();
        }
        efVar.a = true;
        this.a.v(this.b, this.c, this, this.e);
        efVar.a = false;
        d30 d30Var = (d30) efVar.c;
        if (d30Var != null) {
            d30Var.d();
        }
        em0 em0Var3 = (em0) efVar.e;
        if (em0Var3 == null || !em0Var3.h()) {
            return;
        }
        Object[] objArr = em0Var3.b;
        long[] jArr = em0Var3.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            ((d30) objArr[(i2 << 3) + i4]).d();
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        em0Var3.b();
    }

    public final void f(long j, long j2, float f) {
        if (io0.b(this.h, j) && g41.a(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = j;
        this.i = j2;
        this.j = f;
        a();
    }
}

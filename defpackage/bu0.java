package defpackage;

import android.os.Trace;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bu0 implements z90 {
    public final int d;
    public final long e;
    public final cu0 f;
    public o81 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public au0 k;
    public boolean l;
    public final /* synthetic */ p7 m;

    public bu0(p7 p7Var, int i, long j, cu0 cu0Var) {
        this.m = p7Var;
        this.d = i;
        this.e = j;
        this.f = cu0Var;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0154 A[Catch: all -> 0x0143, TryCatch #1 {all -> 0x0143, blocks: (B:70:0x0112, B:72:0x011a, B:74:0x0120, B:78:0x012c, B:81:0x0145, B:82:0x014c, B:84:0x0154, B:88:0x0164, B:89:0x016a), top: B:130:0x0112 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0164 A[Catch: all -> 0x0143, LOOP:1: B:82:0x014c->B:88:0x0164, LOOP_END, TryCatch #1 {all -> 0x0143, blocks: (B:70:0x0112, B:72:0x011a, B:74:0x0120, B:78:0x012c, B:81:0x0145, B:82:0x014c, B:84:0x0154, B:88:0x0164, B:89:0x016a), top: B:130:0x0112 }] */
    /* JADX WARN: Type inference failed for: r11v2, types: [ex, s70] */
    public final boolean a(i5 i5Var) {
        List list;
        au0 au0Var;
        if (!b()) {
            return false;
        }
        Object objB = ((ma0) ((p90) this.m.a).b.a()).b(this.d);
        boolean z = this.g != null;
        cu0 cu0Var = this.f;
        if (!z) {
            long jC = (objB == null || cu0Var.a.b(objB) < 0) ? cu0Var.c : cu0Var.a.c(objB);
            long jA = i5Var.a();
            if ((!this.l || jA <= 0) && jC >= jA) {
                return true;
            }
            long jNanoTime = System.nanoTime();
            Trace.beginSection("compose:lazy:prefetch:compose");
            try {
                c();
                Trace.endSection();
                long jNanoTime2 = System.nanoTime() - jNanoTime;
                if (objB != null) {
                    wl0 wl0Var = cu0Var.a;
                    int iB = wl0Var.b(objB);
                    cu0Var.a.e(cu0.a(cu0Var, jNanoTime2, iB >= 0 ? wl0Var.c[iB] : 0L), objB);
                }
                cu0Var.c = cu0.a(cu0Var, jNanoTime2, cu0Var.c);
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!this.l) {
            if (!this.j) {
                if (i5Var.a() <= 0) {
                    return true;
                }
                Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                try {
                    o81 o81Var = this.g;
                    if (o81Var == null) {
                        throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");
                    }
                    aw0 aw0Var = new aw0();
                    o81Var.b(new h2(19, aw0Var));
                    List list2 = (List) aw0Var.d;
                    if (list2 != null) {
                        au0Var = new au0();
                        au0Var.e = this;
                        au0Var.c = list2;
                        au0Var.d = new List[list2.size()];
                        if (list2.isEmpty()) {
                            throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                        }
                    } else {
                        au0Var = null;
                    }
                    this.k = au0Var;
                    this.j = true;
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            au0 au0Var2 = this.k;
            if (au0Var2 != null) {
                List[] listArr = (List[]) au0Var2.d;
                int i = au0Var2.a;
                List list3 = (List) au0Var2.c;
                if (i < list3.size()) {
                    if (((bu0) au0Var2.e).i) {
                        throw new IllegalStateException("Should not execute nested prefetch on canceled request");
                    }
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (au0Var2.a < list3.size()) {
                        try {
                            if (listArr[au0Var2.a] != null) {
                                list = listArr[au0Var2.a];
                                g60.s(list);
                                while (au0Var2.b < list.size()) {
                                    if (((bu0) list.get(au0Var2.b)).a(i5Var)) {
                                        au0Var2.b++;
                                    }
                                }
                                au0Var2.b = 0;
                                au0Var2.a++;
                            } else if (i5Var.a() > 0) {
                                int i2 = au0Var2.a;
                                aa0 aa0Var = (aa0) list3.get(i2);
                                ?? r11 = aa0Var.a;
                                y90 y90Var = new y90(aa0Var);
                                r11.g(y90Var);
                                listArr[i2] = y90Var.a;
                                list = listArr[au0Var2.a];
                                g60.s(list);
                                while (au0Var2.b < list.size()) {
                                    if (((bu0) list.get(au0Var2.b)).a(i5Var)) {
                                        au0Var2.b++;
                                    }
                                }
                                au0Var2.b = 0;
                                au0Var2.a++;
                            }
                            Trace.endSection();
                            return true;
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                    Trace.endSection();
                }
            }
        }
        if (!this.h) {
            long j = this.e;
            int i3 = (int) (3 & j);
            int i4 = (((i3 & 2) >> 1) * 3) + ((i3 & 1) << 1);
            if ((((int) (j >> 33)) & ((1 << (i4 + 13)) - 1)) - 1 != 0) {
                if ((((1 << (18 - i4)) - 1) & ((int) (j >> (i4 + 46)))) - 1 != 0) {
                    long jC2 = (objB == null || cu0Var.b.b(objB) < 0) ? cu0Var.d : cu0Var.b.c(objB);
                    long jA2 = i5Var.a();
                    if ((!this.l || jA2 <= 0) && jC2 >= jA2) {
                        return true;
                    }
                    long jNanoTime3 = System.nanoTime();
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        f(j);
                        Trace.endSection();
                        long jNanoTime4 = System.nanoTime() - jNanoTime3;
                        if (objB != null) {
                            wl0 wl0Var2 = cu0Var.b;
                            int iB2 = wl0Var2.b(objB);
                            cu0Var.b.e(cu0.a(cu0Var, jNanoTime4, iB2 >= 0 ? wl0Var2.c[iB2] : 0L), objB);
                        }
                        cu0Var.d = cu0.a(cu0Var, jNanoTime4, cu0Var.d);
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
            }
        }
        return false;
    }

    public final boolean b() {
        if (!this.i) {
            int iD = ((ma0) ((p90) this.m.a).b.a()).d();
            int i = this.d;
            if (i >= 0 && i < iD) {
                return true;
            }
        }
        return false;
    }

    public final void c() {
        if (!b()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
        }
        if (this.g != null) {
            throw new IllegalArgumentException("Request was already composed!");
        }
        p7 p7Var = this.m;
        ma0 ma0Var = (ma0) ((p90) p7Var.a).b.a();
        int i = this.d;
        Object objE = ma0Var.e(i);
        this.g = ((q81) p7Var.b).a().g(objE, ((p90) p7Var.a).a(i, objE, ma0Var.b(i)));
    }

    @Override // defpackage.z90
    public final void d() {
        this.l = true;
    }

    @Override // defpackage.z90
    public final void e() {
        if (this.i) {
            return;
        }
        this.i = true;
        o81 o81Var = this.g;
        if (o81Var != null) {
            o81Var.a();
        }
        this.g = null;
    }

    public final void f(long j) {
        if (this.i) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
        }
        if (this.h) {
            throw new IllegalArgumentException("Request was already measured!");
        }
        this.h = true;
        o81 o81Var = this.g;
        if (o81Var == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
        }
        int iD = o81Var.d();
        for (int i = 0; i < iD; i++) {
            o81Var.c(j, i);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.d);
        sb.append(", constraints = ");
        sb.append((Object) rk.k(this.e));
        sb.append(", isComposed = ");
        sb.append(this.g != null);
        sb.append(", isMeasured = ");
        sb.append(this.h);
        sb.append(", isCanceled = ");
        sb.append(this.i);
        sb.append(" }");
        return sb.toString();
    }
}

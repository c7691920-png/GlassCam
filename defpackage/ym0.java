package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ym0 extends fm0 {
    public final fm0 o;
    public boolean p;

    public ym0(int i, v51 v51Var, ex exVar, ex exVar2, fm0 fm0Var) {
        super(i, v51Var, exVar, exVar2);
        this.o = fm0Var;
        fm0Var.k();
    }

    @Override // defpackage.fm0, defpackage.r51
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.fm0
    public final vn0 v() {
        fm0 fm0Var = this.o;
        if (fm0Var.m || fm0Var.c) {
            return new s51();
        }
        em0 em0Var = this.h;
        int i = this.b;
        HashMap mapC = em0Var != null ? x51.c(fm0Var, this, fm0Var.e()) : null;
        Object obj = x51.b;
        synchronized (obj) {
            try {
                x51.d(this);
                if (em0Var == null || em0Var.d == 0) {
                    a();
                } else {
                    vn0 vn0VarY = y(this.o.d(), mapC, this.o.e());
                    if (!vn0VarY.equals(t51.a)) {
                        return vn0VarY;
                    }
                    em0 em0VarW = this.o.w();
                    if (em0VarW != null) {
                        em0VarW.i(em0Var);
                    } else {
                        this.o.A(em0Var);
                        this.h = null;
                    }
                }
                if (this.o.d() < i) {
                    this.o.u();
                }
                fm0 fm0Var2 = this.o;
                fm0Var2.r(fm0Var2.e().b(i).a(this.j));
                this.o.z(i);
                fm0 fm0Var3 = this.o;
                int i2 = this.d;
                this.d = -1;
                if (i2 >= 0) {
                    int[] iArr = fm0Var3.k;
                    g60.v(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i2;
                    fm0Var3.k = iArrCopyOf;
                } else {
                    fm0Var3.getClass();
                }
                fm0 fm0Var4 = this.o;
                v51 v51Var = this.j;
                fm0Var4.getClass();
                synchronized (obj) {
                    fm0Var4.j = fm0Var4.j.d(v51Var);
                    fm0 fm0Var5 = this.o;
                    int[] iArr2 = this.k;
                    fm0Var5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = fm0Var5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            g60.s(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        fm0Var5.k = iArr2;
                    }
                }
                this.m = true;
                if (!this.p) {
                    this.p = true;
                    this.o.l();
                }
                return t51.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

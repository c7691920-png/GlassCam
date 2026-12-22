package defpackage;

import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class fl0 {
    public final c80 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    public fl0(c80 c80Var, long j, int i, boolean z) {
        boolean z2;
        int iG;
        this.a = c80Var;
        this.b = i;
        if (rk.j(j) != 0 || rk.i(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = c80Var.a;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        while (true) {
            if (i2 >= size) {
                z2 = false;
                break;
            }
            ir0 ir0Var = (ir0) arrayList2.get(i2);
            g5 g5Var = ir0Var.a;
            int iH = rk.h(j);
            if (rk.c(j)) {
                iG = rk.g(j) - ((int) Math.ceil(f));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                iG = rk.g(j);
            }
            c5 c5Var = new c5(g5Var, this.b - i3, z, hm.b(iH, iG, 5));
            float fB = c5Var.b() + f;
            ib1 ib1Var = c5Var.d;
            int i4 = i3 + ib1Var.f;
            ArrayList arrayList3 = arrayList2;
            arrayList.add(new hr0(c5Var, ir0Var.b, ir0Var.c, i3, i4, f, fB));
            if (ib1Var.d || (i4 == this.b && i2 != mg.Z(this.a.a))) {
                z2 = true;
                f = fB;
                i3 = i4;
                break;
            } else {
                i2++;
                f = fB;
                i3 = i4;
                arrayList2 = arrayList3;
            }
        }
        this.e = f;
        this.f = i3;
        this.c = z2;
        this.h = arrayList;
        this.d = rk.h(j);
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            hr0 hr0Var = (hr0) arrayList.get(i5);
            ?? r7 = hr0Var.a.f;
            ArrayList arrayList5 = new ArrayList(r7.size());
            int size3 = r7.size();
            for (int i6 = 0; i6 < size3; i6++) {
                vv0 vv0Var = (vv0) r7.get(i6);
                arrayList5.add(vv0Var != null ? vv0Var.e(wk0.a(0.0f, hr0Var.f)) : null);
            }
            rg.g0(arrayList4, arrayList5);
        }
        if (arrayList4.size() < this.a.c.size()) {
            int size4 = this.a.c.size() - arrayList4.size();
            ArrayList arrayList6 = new ArrayList(size4);
            for (int i7 = 0; i7 < size4; i7++) {
                arrayList6.add(null);
            }
            arrayList4 = lg.n0(arrayList4, arrayList6);
        }
        this.g = arrayList4;
    }

    public static void a(fl0 fl0Var, rd rdVar, ta taVar, float f, r31 r31Var, ya1 ya1Var, g60 g60Var) {
        rdVar.f();
        ArrayList arrayList = fl0Var.h;
        if (arrayList.size() <= 1 || (taVar instanceof v61)) {
            f60.q(fl0Var, rdVar, taVar, f, r31Var, ya1Var, g60Var, 3);
        } else if (taVar instanceof p31) {
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i = 0; i < size; i++) {
                hr0 hr0Var = (hr0) arrayList.get(i);
                fB += hr0Var.a.b();
                fMax = Math.max(fMax, hr0Var.a.c());
            }
            Shader shaderB = ((p31) taVar).b(go0.a(fMax, fB));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                hr0 hr0Var2 = (hr0) arrayList.get(i2);
                hr0Var2.a.f(rdVar, new ua(shaderB), f, r31Var, ya1Var, g60Var, 3);
                c5 c5Var = hr0Var2.a;
                rdVar.o(0.0f, c5Var.b());
                matrix.setTranslate(0.0f, -c5Var.b());
                shaderB.setLocalMatrix(matrix);
            }
        }
        rdVar.a();
    }

    public final void b(int i) {
        int i2 = this.f;
        if (i < 0 || i >= i2) {
            throw new IllegalArgumentException(("lineIndex(" + i + ") is out of bounds [0, " + i2 + ')').toString());
        }
    }
}
